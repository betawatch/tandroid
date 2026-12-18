// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ d00(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        bf2 bf2Var;
        ug7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.Jc();
                break;
            case 1:
                zw1Var.Fa("");
                break;
            case 2:
                cm.E2(zw1Var.c1);
                break;
            case 3:
                zw1Var.Gc = true;
                zw1Var.nd(true);
                break;
            case 4:
                fu1 fu1Var = zw1Var.cc;
                if (fu1Var != null) {
                    fu1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                zw1Var.dc(false, true);
                break;
            case 6:
                zw1Var.I9();
                break;
            case 7:
                zw1Var.h8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                zw1Var.j8 = false;
                zw1Var.k8 = 0L;
                zw1Var.l8 = null;
                zw1Var.m8 = null;
                zw1Var.n8 = null;
                zw1Var.o8 = -1;
                zw1Var.i8 = false;
                zw1Var.Od(false);
                zw1Var.q8 = null;
                break;
            case 8:
                zw1Var.Ja(null, zw1Var.M8);
                zw1Var.M8 = null;
                break;
            case 9:
                zw1Var.getNotificationCenter().j(zw1Var.la);
                break;
            case 10:
                zw1Var.h9();
                break;
            case 11:
                ko1 ko1Var = new ko1(zw1Var, (byte) 9);
                if (amd.A()) {
                    ko1Var.run();
                    break;
                } else {
                    x1b x1bVar = new x1b((Object) ko1Var, (byte) 19);
                    amd.h.add(x1bVar);
                    cm.g3(x1bVar, 150L);
                    break;
                }
            case 12:
                zw1Var.c5();
                break;
            case 13:
                zw1Var.Nc(true);
                break;
            case 14:
                cm.e0(zw1Var.D0, new ao0((byte) 4));
                iv1 iv1Var = zw1Var.G0;
                if (iv1Var != null) {
                    iv1Var.J(true);
                    break;
                }
                break;
            case 15:
                cm.e0(zw1Var.D0, new ao0(b2));
                iv1 iv1Var2 = zw1Var.G0;
                if (iv1Var2 != null) {
                    iv1Var2.J(false);
                    break;
                }
                break;
            case 16:
                zw1Var.kd();
                break;
            case 17:
                zw1Var.r5();
                break;
            case 18:
                zw1Var.d0.q1();
                break;
            case 19:
                zw1Var.l9();
                break;
            case 20:
                zw1 zw1Var2 = this.b;
                int i = zw1Var2.vc;
                if (i != 0) {
                    zw1Var2.l(i, zw1Var2.wc, zw1Var2.xc, zw1Var2.yc ? 1 : 0, zw1Var2.zc, zw1Var2.Ac);
                    zw1Var2.vc = 0;
                    break;
                }
                break;
            case 21:
                if (!zw1Var.D3 && zw1Var.D0 != null && zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
                    v7d v7dVar = zw1Var.N2;
                    if (v7dVar == null) {
                        nv1 nv1Var = zw1Var.p1;
                        int indexOfChild = nv1Var.indexOfChild(zw1Var.X);
                        if (indexOfChild != -1) {
                            v7d v7dVar2 = new v7d(zw1Var.getParentActivity());
                            zw1Var.N2 = v7dVar2;
                            v7dVar2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            zw1Var.N2.l(zw1Var.O, null);
                            nv1Var.addView(zw1Var.N2, indexOfChild + 1, zdf.e(-1, v18.f2, 55));
                        }
                    } else if (v7dVar.c0) {
                    }
                    int childCount = zw1Var.D0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = zw1Var.D0.getChildAt(i2);
                        if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && messageObject.T3() && messageObject.u4()) {
                            v7d v7dVar3 = zw1Var.N2;
                            int[] iArr = (int[]) v7dVar3.q1;
                            if (v7dVar3.getParent() instanceof View) {
                                bf2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) v7dVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > cm.M(80.0f)) {
                                    for (bi9 bi9Var : (bi9[]) v7dVar3.p1) {
                                        bi9Var.J(0, false, false);
                                        bi9Var.start();
                                    }
                                    v7dVar3.y(cm.M(5.0f) + bf2Var.getChecksX() + (i3 - iArr[0]), f + bf2Var.getChecksY() + cm.M(6.0f), true);
                                    zw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                zw1Var.i9();
                break;
            case 23:
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null && zw1Var.tc != 5) {
                    ot1Var.q1();
                    break;
                }
                break;
            case 24:
                qg2 qg2Var = ((qg2[]) zw1Var.f0.b)[0];
                t3b t3bVar = qg2Var.d;
                t3b t3bVar2 = qg2Var.e;
                zw1Var.X1 = !zw1Var.X1;
                t3bVar.setPivotX(0.0f);
                t3bVar2.setPivotX(0.0f);
                if (zw1Var.X1) {
                    t3bVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    t3bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    t3bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    t3bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                cm.g3(zw1Var.Y1, 6000L);
                break;
            case 25:
                d51.b0(zw1Var).I(R.raw.chats_infotip, on6.M0(2131753277, null), on6.M0(2131753278, null)).j();
                break;
            case 26:
                zw1Var.s5(false);
                break;
            case 27:
                zw1Var.L9();
                break;
            case 28:
                zw1Var.U9();
                break;
            default:
                if (zw1Var.getUserConfig().p()) {
                    zw1Var.Rc = null;
                    zw1Var.Hd(true);
                    d51.b0(zw1Var).c(on6.M0(2131754481, null)).j();
                    zw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    zw1Var.showDialog(new m09((e) zw1Var, 3, true));
                    break;
                }
        }
    }
}
