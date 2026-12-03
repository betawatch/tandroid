// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ lz(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ld2 ld2Var;
        s87 messageObject;
        byte b = this.a;
        byte b2 = 5;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Dc();
                break;
            case 1:
                bw1Var.Ba("");
                break;
            case 2:
                bw1Var.uc = true;
                bw1Var.fd(true);
                break;
            case 3:
                ht1 ht1Var = bw1Var.Qb;
                if (ht1Var != null) {
                    ht1Var.requestLayout();
                    break;
                }
                break;
            case 4:
                bw1Var.E9();
                break;
            case 5:
                bw1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                bw1Var.g8 = false;
                bw1Var.h8 = 0L;
                bw1Var.i8 = null;
                bw1Var.j8 = null;
                bw1Var.k8 = null;
                bw1Var.l8 = -1;
                bw1Var.f8 = false;
                bw1Var.Gd(false);
                bw1Var.n8 = null;
                break;
            case 6:
                FrameLayout.LayoutParams e = sye.e(-1, -2, 87);
                e.bottomMargin = bw1Var.a0.getMeasuredHeight();
                bw1Var.m1.addView(bw1Var.N1, e);
                bw1Var.N1.setTranslationY(-ol.n);
                bw1Var.N1.p(0.0f, bw1Var.a0.getEmojiButton().getX() + ol.M(22.0f));
                bw1Var.N1.w();
                break;
            case 7:
                bw1Var.Wb(false, true);
                break;
            case 8:
                bw1Var.getNotificationCenter().j(bw1Var.ea);
                break;
            case 9:
                bw1Var.d9();
                break;
            case 10:
                in1 in1Var = new in1(bw1Var, (byte) 13);
                if (b7d.A()) {
                    in1Var.run();
                    break;
                } else {
                    opa opaVar = new opa((Object) in1Var, (byte) 20);
                    b7d.h.add(opaVar);
                    ol.e3(opaVar, 150L);
                    break;
                }
            case 11:
                bw1Var.W4();
                break;
            case 12:
                bw1Var.Fa(null, bw1Var.J8);
                bw1Var.J8 = null;
                break;
            case 13:
                ol.e0(bw1Var.A0, new ym0(b2));
                ku1 ku1Var = bw1Var.D0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    break;
                }
                break;
            case 14:
                ol.e0(bw1Var.A0, new ym0((byte) 4));
                ku1 ku1Var2 = bw1Var.D0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    break;
                }
                break;
            case 15:
                bw1Var.cd();
                break;
            case 16:
                bw1Var.l5();
                break;
            case 17:
                bw1Var.a0.o1();
                break;
            case 18:
                bw1 bw1Var2 = this.b;
                int i = bw1Var2.jc;
                if (i != 0) {
                    bw1Var2.k(i, bw1Var2.kc, bw1Var2.lc, bw1Var2.mc ? 1 : 0, bw1Var2.nc, bw1Var2.oc);
                    bw1Var2.jc = 0;
                    break;
                }
                break;
            case 19:
                if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    zsc zscVar = bw1Var.K2;
                    if (zscVar == null) {
                        pu1 pu1Var = bw1Var.m1;
                        int indexOfChild = pu1Var.indexOfChild(bw1Var.U);
                        if (indexOfChild != -1) {
                            zsc zscVar2 = new zsc(bw1Var.getParentActivity());
                            bw1Var.K2 = zscVar2;
                            zscVar2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            bw1Var.K2.l(bw1Var.L);
                            pu1Var.addView(bw1Var.K2, indexOfChild + 1, sye.e(-1, ds7.f2, 55));
                        }
                    } else if (zscVar.W) {
                    }
                    int childCount = bw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = bw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            zsc zscVar3 = bw1Var.K2;
                            int[] iArr = (int[]) zscVar3.Z0;
                            if (zscVar3.getParent() instanceof View) {
                                ld2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) zscVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > ol.M(80.0f)) {
                                    for (k79 k79Var : (k79[]) zscVar3.Y0) {
                                        k79Var.J(0, false, false);
                                        k79Var.start();
                                    }
                                    zscVar3.x(ol.M(5.0f) + ld2Var.getChecksX() + (i3 - iArr[0]), f + ld2Var.getChecksY() + ol.M(6.0f), true);
                                    bw1Var.getMessagesController().u4(0L, "NEWCOMER_TICKS");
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
            case 20:
                bw1Var.e9();
                break;
            case 21:
                bw1Var.h9();
                break;
            case 22:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.hc != 5) {
                    ns1Var.o1();
                    break;
                }
                break;
            case 23:
                we2 we2Var = ((we2[]) bw1Var.c0.b)[0];
                tra traVar = we2Var.d;
                tra traVar2 = we2Var.e;
                bw1Var.U1 = !bw1Var.U1;
                traVar.setPivotX(0.0f);
                traVar2.setPivotX(0.0f);
                if (bw1Var.U1) {
                    traVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    traVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    traVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    traVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                ol.e3(bw1Var.V1, 6000L);
                break;
            case 24:
                b41.b0(bw1Var).I(R.raw.chats_infotip, of6.M0(2131753275, null), of6.M0(2131753276, null)).j();
                break;
            case 25:
                bw1Var.m5(false);
                break;
            case 26:
                bw1Var.Q9();
                break;
            case 27:
                if (bw1Var.getUserConfig().p()) {
                    bw1Var.Fc = null;
                    bw1Var.zd(true);
                    b41.b0(bw1Var).c(of6.M0(2131754481, null)).j();
                    bw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    bw1Var.showDialog(new cq8((e) bw1Var, 3, true));
                    break;
                }
            case 28:
                ol.C2(bw1Var.Z0);
                break;
            default:
                bw1Var.H9();
                break;
        }
    }
}
