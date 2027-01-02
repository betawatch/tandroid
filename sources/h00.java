// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ h00(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        nb2 nb2Var;
        n57 messageObject;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 0;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.Vc();
                break;
            case 1:
                ku1Var.Ma("");
                break;
            case 2:
                pm.F2(ku1Var.d1);
                break;
            case 3:
                ku1Var.Lc = true;
                ku1Var.Ad(true);
                break;
            case 4:
                es1 es1Var = ku1Var.fc;
                if (es1Var != null) {
                    es1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                ku1Var.nc(false, true);
                break;
            case 6:
                ku1Var.P9();
                break;
            case 7:
                ku1Var.k8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ku1Var.m8 = false;
                ku1Var.n8 = 0L;
                ku1Var.o8 = null;
                ku1Var.p8 = null;
                ku1Var.q8 = null;
                ku1Var.r8 = -1;
                ku1Var.l8 = false;
                ku1Var.be(false);
                ku1Var.t8 = null;
                break;
            case 8:
                ku1Var.Qa(null, ku1Var.P8);
                ku1Var.P8 = null;
                break;
            case 9:
                ku1Var.getNotificationCenter().j(ku1Var.oa);
                break;
            case 10:
                ku1Var.o9();
                break;
            case 11:
                hm1 hm1Var = new hm1(ku1Var, (byte) 9);
                if (l9g.z()) {
                    hm1Var.run();
                    break;
                } else {
                    g9g g9gVar = new g9g(hm1Var, b3);
                    l9g.h.add(g9gVar);
                    pm.i3(g9gVar, 150L);
                    break;
                }
            case 12:
                ku1Var.d5();
                break;
            case 13:
                ku1Var.Zc(true);
                break;
            case 14:
                pm.e0(ku1Var.E0, new rn0((byte) 4));
                et1 et1Var = ku1Var.H0;
                if (et1Var != null) {
                    et1Var.J(true);
                    break;
                }
                break;
            case 15:
                pm.e0(ku1Var.E0, new rn0(b2));
                et1 et1Var2 = ku1Var.H0;
                if (et1Var2 != null) {
                    et1Var2.J(false);
                    break;
                }
                break;
            case 16:
                ku1Var.xd();
                break;
            case 17:
                ku1Var.s5();
                break;
            case 18:
                ku1Var.e0.v1();
                break;
            case 19:
                ku1Var.s9();
                break;
            case 20:
                ku1 ku1Var2 = this.b;
                int i = ku1Var2.Ac;
                if (i != 0) {
                    ku1Var2.m(i, ku1Var2.Bc, ku1Var2.Cc, ku1Var2.Dc ? 1 : 0, ku1Var2.Ec, ku1Var2.Fc);
                    ku1Var2.Ac = 0;
                    break;
                }
                break;
            case 21:
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var != null && ku1Var.wc != 5) {
                    pr1Var.v1();
                    break;
                }
                break;
            case 22:
                xc2 xc2Var = ((xc2[]) ku1Var.g0.b)[0];
                nka nkaVar = xc2Var.d;
                nka nkaVar2 = xc2Var.e;
                ku1Var.Y1 = !ku1Var.Y1;
                nkaVar.setPivotX(0.0f);
                nkaVar2.setPivotX(0.0f);
                if (ku1Var.Y1) {
                    nkaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    nkaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    nkaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    nkaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                pm.i3(ku1Var.Z1, 6000L);
                break;
            case 23:
                if (!ku1Var.E3 && ku1Var.E0 != null && ku1Var.getParentActivity() != null && ku1Var.fragmentView != null) {
                    vvf vvfVar = ku1Var.O2;
                    if (vvfVar == null) {
                        it1 it1Var = ku1Var.q1;
                        int indexOfChild = it1Var.indexOfChild(ku1Var.Y);
                        if (indexOfChild != -1) {
                            vvf vvfVar2 = new vvf(ku1Var.getParentActivity());
                            ku1Var.O2 = vvfVar2;
                            vvfVar2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            ku1Var.O2.l(ku1Var.P, null);
                            it1Var.addView(ku1Var.O2, indexOfChild + 1, f2i.e(-1, jq7.f2, 55));
                        }
                    } else if (vvfVar.c0) {
                    }
                    int childCount = ku1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = ku1Var.E0.getChildAt(i2);
                        if ((childAt instanceof nb2) && (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) != null && messageObject.c4() && messageObject.D4()) {
                            vvf vvfVar3 = ku1Var.O2;
                            int[] iArr = (int[]) vvfVar3.q1;
                            if (vvfVar3.getParent() instanceof View) {
                                nb2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) vvfVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > pm.M(80.0f)) {
                                    for (n39 n39Var : (n39[]) vvfVar3.p1) {
                                        n39Var.J(0, false, false);
                                        n39Var.start();
                                    }
                                    vvfVar3.z(pm.M(5.0f) + nb2Var.getChecksX() + (i3 - iArr[0]), f + nb2Var.getChecksY() + pm.M(6.0f), true);
                                    ku1Var.getMessagesController().A4(0L, "NEWCOMER_TICKS");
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
            case 24:
                ku1Var.showDialog(new gn8((e) ku1Var, 2, false));
                break;
            case 25:
                ku1Var.p9();
                break;
            case 26:
                d41.b0(ku1Var).I(R.raw.chats_infotip, md6.M0(2131753245, null), md6.M0(2131753246, null)).j();
                break;
            case 27:
                ku1Var.t5(false);
                break;
            case 28:
                ku1Var.S9();
                break;
            default:
                ku1Var.ba();
                break;
        }
    }
}
