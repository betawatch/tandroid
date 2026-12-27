// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ b10(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vf2 vf2Var;
        hh7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.Tc();
                break;
            case 1:
                qx1Var.Ma("");
                break;
            case 2:
                an.F2(qx1Var.d1);
                break;
            case 3:
                qx1Var.Lc = true;
                qx1Var.yd(true);
                break;
            case 4:
                vu1 vu1Var = qx1Var.fc;
                if (vu1Var != null) {
                    vu1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                qx1Var.lc(false, true);
                break;
            case 6:
                qx1Var.P9();
                break;
            case 7:
                qx1Var.k8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                qx1Var.m8 = false;
                qx1Var.n8 = 0L;
                qx1Var.o8 = null;
                qx1Var.p8 = null;
                qx1Var.q8 = null;
                qx1Var.r8 = -1;
                qx1Var.l8 = false;
                qx1Var.Zd(false);
                qx1Var.t8 = null;
                break;
            case 8:
                qx1Var.Qa(null, qx1Var.P8);
                qx1Var.P8 = null;
                break;
            case 9:
                qx1Var.getNotificationCenter().j(qx1Var.oa);
                break;
            case 10:
                qx1Var.o9();
                break;
            case 11:
                qo1 qo1Var = new qo1(qx1Var, (byte) 10);
                if (g6f.z()) {
                    qo1Var.run();
                    break;
                } else {
                    e2b e2bVar = new e2b((Object) qo1Var, (byte) 20);
                    g6f.h.add(e2bVar);
                    an.i3(e2bVar, 150L);
                    break;
                }
            case 12:
                qx1Var.d5();
                break;
            case 13:
                qx1Var.Xc(true);
                break;
            case 14:
                an.e0(qx1Var.E0, new wo0((byte) 4));
                yv1 yv1Var = qx1Var.H0;
                if (yv1Var != null) {
                    yv1Var.J(true);
                    break;
                }
                break;
            case 15:
                an.e0(qx1Var.E0, new wo0(b2));
                yv1 yv1Var2 = qx1Var.H0;
                if (yv1Var2 != null) {
                    yv1Var2.J(false);
                    break;
                }
                break;
            case 16:
                qx1Var.vd();
                break;
            case 17:
                qx1Var.s5();
                break;
            case 18:
                qx1Var.e0.u1();
                break;
            case 19:
                qx1Var.s9();
                break;
            case 20:
                qx1 qx1Var2 = this.b;
                int i = qx1Var2.Ac;
                if (i != 0) {
                    qx1Var2.l(i, qx1Var2.Bc, qx1Var2.Cc, qx1Var2.Dc ? 1 : 0, qx1Var2.Ec, qx1Var2.Fc);
                    qx1Var2.Ac = 0;
                    break;
                }
                break;
            case 21:
                if (!qx1Var.E3 && qx1Var.E0 != null && qx1Var.getParentActivity() != null && qx1Var.fragmentView != null) {
                    yre yreVar = qx1Var.O2;
                    if (yreVar == null) {
                        dw1 dw1Var = qx1Var.q1;
                        int indexOfChild = dw1Var.indexOfChild(qx1Var.Y);
                        if (indexOfChild != -1) {
                            yre yreVar2 = new yre(qx1Var.getParentActivity());
                            qx1Var.O2 = yreVar2;
                            yreVar2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            qx1Var.O2.l(qx1Var.P, null);
                            dw1Var.addView(qx1Var.O2, indexOfChild + 1, hyg.e(-1, q28.f2, 55));
                        }
                    } else if (yreVar.c0) {
                    }
                    int childCount = qx1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = qx1Var.E0.getChildAt(i2);
                        if ((childAt instanceof vf2) && (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) != null && messageObject.a4() && messageObject.B4()) {
                            yre yreVar3 = qx1Var.O2;
                            int[] iArr = (int[]) yreVar3.q1;
                            if (yreVar3.getParent() instanceof View) {
                                vf2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) yreVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > an.M(80.0f)) {
                                    for (qi9 qi9Var : (qi9[]) yreVar3.p1) {
                                        qi9Var.J(0, false, false);
                                        qi9Var.start();
                                    }
                                    yreVar3.z(an.M(5.0f) + vf2Var.getChecksX() + (i3 - iArr[0]), f + vf2Var.getChecksY() + an.M(6.0f), true);
                                    qx1Var.getMessagesController().C4(0L, "NEWCOMER_TICKS");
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
                qx1Var.showDialog(new w09((e) qx1Var, 2, false));
                break;
            case 23:
                qx1Var.p9();
                break;
            case 24:
                du1 du1Var = qx1Var.e0;
                if (du1Var != null && qx1Var.wc != 5) {
                    du1Var.u1();
                    break;
                }
                break;
            case 25:
                jh2 jh2Var = ((jh2[]) qx1Var.g0.b)[0];
                j4b j4bVar = jh2Var.d;
                j4b j4bVar2 = jh2Var.e;
                qx1Var.Y1 = !qx1Var.Y1;
                j4bVar.setPivotX(0.0f);
                j4bVar2.setPivotX(0.0f);
                if (qx1Var.Y1) {
                    j4bVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    j4bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    j4bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    j4bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                an.i3(qx1Var.Z1, 6000L);
                break;
            case 26:
                w51.b0(qx1Var).I(R.raw.chats_infotip, oo6.M0(2131753245, null), oo6.M0(2131753246, null)).j();
                break;
            case 27:
                qx1Var.t5(false);
                break;
            case 28:
                qx1Var.S9();
                break;
            default:
                qx1Var.ba();
                break;
        }
    }
}
