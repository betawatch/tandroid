// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ b10(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wf2 wf2Var;
        vh7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.Tc();
                break;
            case 1:
                rx1Var.Ma("");
                break;
            case 2:
                an.F2(rx1Var.d1);
                break;
            case 3:
                rx1Var.Lc = true;
                rx1Var.yd(true);
                break;
            case 4:
                wu1 wu1Var = rx1Var.fc;
                if (wu1Var != null) {
                    wu1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                rx1Var.lc(false, true);
                break;
            case 6:
                rx1Var.P9();
                break;
            case 7:
                rx1Var.k8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                rx1Var.m8 = false;
                rx1Var.n8 = 0L;
                rx1Var.o8 = null;
                rx1Var.p8 = null;
                rx1Var.q8 = null;
                rx1Var.r8 = -1;
                rx1Var.l8 = false;
                rx1Var.Zd(false);
                rx1Var.t8 = null;
                break;
            case 8:
                rx1Var.Qa(null, rx1Var.P8);
                rx1Var.P8 = null;
                break;
            case 9:
                rx1Var.getNotificationCenter().j(rx1Var.oa);
                break;
            case 10:
                rx1Var.o9();
                break;
            case 11:
                ro1 ro1Var = new ro1(rx1Var, (byte) 10);
                if (v7f.z()) {
                    ro1Var.run();
                    break;
                } else {
                    d3b d3bVar = new d3b((Object) ro1Var, (byte) 20);
                    v7f.h.add(d3bVar);
                    an.i3(d3bVar, 150L);
                    break;
                }
            case 12:
                rx1Var.d5();
                break;
            case 13:
                rx1Var.Xc(true);
                break;
            case 14:
                an.e0(rx1Var.E0, new wo0((byte) 4));
                zv1 zv1Var = rx1Var.H0;
                if (zv1Var != null) {
                    zv1Var.J(true);
                    break;
                }
                break;
            case 15:
                an.e0(rx1Var.E0, new wo0(b2));
                zv1 zv1Var2 = rx1Var.H0;
                if (zv1Var2 != null) {
                    zv1Var2.J(false);
                    break;
                }
                break;
            case 16:
                rx1Var.vd();
                break;
            case 17:
                rx1Var.s5();
                break;
            case 18:
                rx1Var.e0.u1();
                break;
            case 19:
                rx1Var.s9();
                break;
            case 20:
                rx1 rx1Var2 = this.b;
                int i = rx1Var2.Ac;
                if (i != 0) {
                    rx1Var2.l(i, rx1Var2.Bc, rx1Var2.Cc, rx1Var2.Dc ? 1 : 0, rx1Var2.Ec, rx1Var2.Fc);
                    rx1Var2.Ac = 0;
                    break;
                }
                break;
            case 21:
                if (!rx1Var.E3 && rx1Var.E0 != null && rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
                    nte nteVar = rx1Var.O2;
                    if (nteVar == null) {
                        ew1 ew1Var = rx1Var.q1;
                        int indexOfChild = ew1Var.indexOfChild(rx1Var.Y);
                        if (indexOfChild != -1) {
                            nte nteVar2 = new nte(rx1Var.getParentActivity());
                            rx1Var.O2 = nteVar2;
                            nteVar2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            rx1Var.O2.l(rx1Var.P, null);
                            ew1Var.addView(rx1Var.O2, indexOfChild + 1, tzg.e(-1, e38.f2, 55));
                        }
                    } else if (nteVar.c0) {
                    }
                    int childCount = rx1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = rx1Var.E0.getChildAt(i2);
                        if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && messageObject.a4() && messageObject.B4()) {
                            nte nteVar3 = rx1Var.O2;
                            int[] iArr = (int[]) nteVar3.q1;
                            if (nteVar3.getParent() instanceof View) {
                                wf2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) nteVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > an.M(80.0f)) {
                                    for (qj9 qj9Var : (qj9[]) nteVar3.p1) {
                                        qj9Var.J(0, false, false);
                                        qj9Var.start();
                                    }
                                    nteVar3.z(an.M(5.0f) + wf2Var.getChecksX() + (i3 - iArr[0]), f + wf2Var.getChecksY() + an.M(6.0f), true);
                                    rx1Var.getMessagesController().C4(0L, "NEWCOMER_TICKS");
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    break;
                }
                break;
            case 22:
                rx1Var.showDialog(new w19((e) rx1Var, 2, false));
                break;
            case 23:
                rx1Var.p9();
                break;
            case 24:
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null && rx1Var.wc != 5) {
                    eu1Var.u1();
                    break;
                }
                break;
            case 25:
                kh2 kh2Var = ((kh2[]) rx1Var.g0.b)[0];
                i5b i5bVar = kh2Var.d;
                i5b i5bVar2 = kh2Var.e;
                rx1Var.Y1 = !rx1Var.Y1;
                i5bVar.setPivotX(0.0f);
                i5bVar2.setPivotX(0.0f);
                if (rx1Var.Y1) {
                    i5bVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    i5bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    i5bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    i5bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                an.i3(rx1Var.Z1, 6000L);
                break;
            case 26:
                x51.b0(rx1Var).I(R.raw.chats_infotip, qo6.M0(2131753245, null), qo6.M0(2131753246, null)).j();
                break;
            case 27:
                rx1Var.t5(false);
                break;
            case 28:
                rx1Var.S9();
                break;
            default:
                rx1Var.ba();
                break;
        }
    }
}
