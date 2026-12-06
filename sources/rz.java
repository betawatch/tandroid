// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ rz(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        qd2 qd2Var;
        k97 messageObject;
        byte b = this.a;
        byte b2 = 5;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Ec();
                break;
            case 1:
                gw1Var.Ba("");
                break;
            case 2:
                ul.D2(gw1Var.Z0);
                break;
            case 3:
                gw1Var.zc = true;
                gw1Var.hd(true);
                break;
            case 4:
                mt1 mt1Var = gw1Var.Vb;
                if (mt1Var != null) {
                    mt1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                gw1Var.Xb(false, true);
                break;
            case 6:
                gw1Var.E9();
                break;
            case 7:
                gw1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                gw1Var.g8 = false;
                gw1Var.h8 = 0L;
                gw1Var.i8 = null;
                gw1Var.j8 = null;
                gw1Var.k8 = null;
                gw1Var.l8 = -1;
                gw1Var.f8 = false;
                gw1Var.Id(false);
                gw1Var.n8 = null;
                break;
            case 8:
                gw1Var.Fa(null, gw1Var.J8);
                gw1Var.J8 = null;
                break;
            case 9:
                gw1Var.getNotificationCenter().j(gw1Var.ea);
                break;
            case 10:
                gw1Var.d9();
                break;
            case 11:
                nn1 nn1Var = new nn1(gw1Var, (byte) 9);
                if (z8d.A()) {
                    nn1Var.run();
                    break;
                } else {
                    jra jraVar = new jra((Object) nn1Var, (byte) 19);
                    z8d.h.add(jraVar);
                    ul.f3(jraVar, 150L);
                    break;
                }
            case 12:
                gw1Var.W4();
                break;
            case 13:
                gw1Var.Ic(true);
                break;
            case 14:
                ul.e0(gw1Var.A0, new en0((byte) 4));
                pu1 pu1Var = gw1Var.D0;
                if (pu1Var != null) {
                    pu1Var.J(true);
                    break;
                }
                break;
            case 15:
                ul.e0(gw1Var.A0, new en0(b2));
                pu1 pu1Var2 = gw1Var.D0;
                if (pu1Var2 != null) {
                    pu1Var2.J(false);
                    break;
                }
                break;
            case 16:
                gw1Var.ed();
                break;
            case 17:
                gw1Var.l5();
                break;
            case 18:
                gw1Var.h9();
                break;
            case 19:
                gw1Var.a0.n1();
                break;
            case 20:
                gw1 gw1Var2 = this.b;
                int i = gw1Var2.oc;
                if (i != 0) {
                    gw1Var2.k(i, gw1Var2.pc, gw1Var2.qc, gw1Var2.rc ? 1 : 0, gw1Var2.sc, gw1Var2.tc);
                    gw1Var2.oc = 0;
                    break;
                }
                break;
            case 21:
                if (!gw1Var.A3 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    wuc wucVar = gw1Var.K2;
                    if (wucVar == null) {
                        uu1 uu1Var = gw1Var.m1;
                        int indexOfChild = uu1Var.indexOfChild(gw1Var.U);
                        if (indexOfChild != -1) {
                            wuc wucVar2 = new wuc(gw1Var.getParentActivity());
                            gw1Var.K2 = wucVar2;
                            wucVar2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            gw1Var.K2.l(gw1Var.L);
                            uu1Var.addView(gw1Var.K2, indexOfChild + 1, n0f.e(-1, yt7.f2, 55));
                        }
                    } else if (wucVar.W) {
                    }
                    int childCount = gw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = gw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            wuc wucVar3 = gw1Var.K2;
                            int[] iArr = (int[]) wucVar3.n1;
                            if (wucVar3.getParent() instanceof View) {
                                qd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) wucVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > ul.M(80.0f)) {
                                    for (d99 d99Var : (d99[]) wucVar3.m1) {
                                        d99Var.J(0, false, false);
                                        d99Var.start();
                                    }
                                    wucVar3.x(ul.M(5.0f) + qd2Var.getChecksX() + (i3 - iArr[0]), f + qd2Var.getChecksY() + ul.M(6.0f), true);
                                    gw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                gw1Var.e9();
                break;
            case 23:
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null && gw1Var.mc != 5) {
                    ts1Var.n1();
                    break;
                }
                break;
            case 24:
                bf2 bf2Var = ((bf2[]) gw1Var.c0.b)[0];
                tta ttaVar = bf2Var.d;
                tta ttaVar2 = bf2Var.e;
                gw1Var.U1 = !gw1Var.U1;
                ttaVar.setPivotX(0.0f);
                ttaVar2.setPivotX(0.0f);
                if (gw1Var.U1) {
                    ttaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    ttaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    ttaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    ttaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                ul.f3(gw1Var.V1, 6000L);
                break;
            case 25:
                h41.b0(gw1Var).I(R.raw.chats_infotip, fg6.M0(2131753276, null), fg6.M0(2131753277, null)).j();
                break;
            case 26:
                gw1Var.m5(false);
                break;
            case 27:
                gw1Var.H9();
                break;
            case 28:
                gw1Var.Q9();
                break;
            default:
                if (gw1Var.getUserConfig().p()) {
                    gw1Var.Kc = null;
                    gw1Var.Bd(true);
                    h41.b0(gw1Var).c(fg6.M0(2131754481, null)).j();
                    gw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    gw1Var.showDialog(new tr8((e) gw1Var, 3, true));
                    break;
                }
        }
    }
}
