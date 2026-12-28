// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ m00(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        od2 od2Var;
        xa7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.Tc();
                break;
            case 1:
                yv1Var.Ma("");
                break;
            case 2:
                nm.F2(yv1Var.d1);
                break;
            case 3:
                yv1Var.Lc = true;
                yv1Var.yd(true);
                break;
            case 4:
                it1 it1Var = yv1Var.fc;
                if (it1Var != null) {
                    it1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                yv1Var.lc(false, true);
                break;
            case 6:
                yv1Var.P9();
                break;
            case 7:
                yv1Var.k8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                yv1Var.m8 = false;
                yv1Var.n8 = 0L;
                yv1Var.o8 = null;
                yv1Var.p8 = null;
                yv1Var.q8 = null;
                yv1Var.r8 = -1;
                yv1Var.l8 = false;
                yv1Var.Zd(false);
                yv1Var.t8 = null;
                break;
            case 8:
                yv1Var.Qa(null, yv1Var.P8);
                yv1Var.P8 = null;
                break;
            case 9:
                yv1Var.getNotificationCenter().j(yv1Var.oa);
                break;
            case 10:
                yv1Var.o9();
                break;
            case 11:
                gn1 gn1Var = new gn1(yv1Var, (byte) 10);
                if (fyf.z()) {
                    gn1Var.run();
                    break;
                } else {
                    uaa uaaVar = new uaa((Object) gn1Var, (byte) 24);
                    fyf.h.add(uaaVar);
                    nm.i3(uaaVar, 150L);
                    break;
                }
            case 12:
                yv1Var.d5();
                break;
            case 13:
                yv1Var.Xc(true);
                break;
            case 14:
                nm.e0(yv1Var.E0, new ao0((byte) 4));
                ku1 ku1Var = yv1Var.H0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    break;
                }
                break;
            case 15:
                nm.e0(yv1Var.E0, new ao0(b2));
                ku1 ku1Var2 = yv1Var.H0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    break;
                }
                break;
            case 16:
                yv1Var.vd();
                break;
            case 17:
                yv1Var.s5();
                break;
            case 18:
                yv1Var.e0.u1();
                break;
            case 19:
                yv1Var.s9();
                break;
            case 20:
                yv1 yv1Var2 = this.b;
                int i = yv1Var2.Ac;
                if (i != 0) {
                    yv1Var2.l(i, yv1Var2.Bc, yv1Var2.Cc, yv1Var2.Dc ? 1 : 0, yv1Var2.Ec, yv1Var2.Fc);
                    yv1Var2.Ac = 0;
                    break;
                }
                break;
            case 21:
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null && yv1Var.wc != 5) {
                    rs1Var.u1();
                    break;
                }
                break;
            case 22:
                bf2 bf2Var = ((bf2[]) yv1Var.g0.b)[0];
                hua huaVar = bf2Var.d;
                hua huaVar2 = bf2Var.e;
                yv1Var.Y1 = !yv1Var.Y1;
                huaVar.setPivotX(0.0f);
                huaVar2.setPivotX(0.0f);
                if (yv1Var.Y1) {
                    huaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    huaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    huaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    huaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                nm.i3(yv1Var.Z1, 6000L);
                break;
            case 23:
                if (!yv1Var.E3 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    zjf zjfVar = yv1Var.O2;
                    if (zjfVar == null) {
                        pu1 pu1Var = yv1Var.q1;
                        int indexOfChild = pu1Var.indexOfChild(yv1Var.Y);
                        if (indexOfChild != -1) {
                            zjf zjfVar2 = new zjf(yv1Var.getParentActivity());
                            yv1Var.O2 = zjfVar2;
                            zjfVar2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            yv1Var.O2.l(yv1Var.P, null);
                            pu1Var.addView(yv1Var.O2, indexOfChild + 1, nqh.e(-1, yv7.f2, 55));
                        }
                    } else if (zjfVar.c0) {
                    }
                    int childCount = yv1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = yv1Var.E0.getChildAt(i2);
                        if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject.b4() && messageObject.C4()) {
                            zjf zjfVar3 = yv1Var.O2;
                            int[] iArr = (int[]) zjfVar3.q1;
                            if (zjfVar3.getParent() instanceof View) {
                                od2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) zjfVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > nm.M(80.0f)) {
                                    for (pa9 pa9Var : (pa9[]) zjfVar3.p1) {
                                        pa9Var.J(0, false, false);
                                        pa9Var.start();
                                    }
                                    zjfVar3.z(nm.M(5.0f) + od2Var.getChecksX() + (i3 - iArr[0]), f + od2Var.getChecksY() + nm.M(6.0f), true);
                                    yv1Var.getMessagesController().C4(0L, "NEWCOMER_TICKS");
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
                yv1Var.showDialog(new lt8((e) yv1Var, 2, false));
                break;
            case 25:
                yv1Var.p9();
                break;
            case 26:
                u41.b0(yv1Var).I(R.raw.chats_infotip, ki6.M0(2131753245, null), ki6.M0(2131753246, null)).j();
                break;
            case 27:
                yv1Var.t5(false);
                break;
            case 28:
                yv1Var.S9();
                break;
            default:
                yv1Var.ba();
                break;
        }
    }
}
