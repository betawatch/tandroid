// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ mz(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ld2 ld2Var;
        e97 messageObject;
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
                pl.D2(bw1Var.Z0);
                break;
            case 3:
                bw1Var.zc = true;
                bw1Var.gd(true);
                break;
            case 4:
                ht1 ht1Var = bw1Var.Vb;
                if (ht1Var != null) {
                    ht1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                bw1Var.Xb(false, true);
                break;
            case 6:
                bw1Var.E9();
                break;
            case 7:
                bw1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                bw1Var.g8 = false;
                bw1Var.h8 = 0L;
                bw1Var.i8 = null;
                bw1Var.j8 = null;
                bw1Var.k8 = null;
                bw1Var.l8 = -1;
                bw1Var.f8 = false;
                bw1Var.Hd(false);
                bw1Var.n8 = null;
                break;
            case 8:
                bw1Var.Fa(null, bw1Var.J8);
                bw1Var.J8 = null;
                break;
            case 9:
                bw1Var.getNotificationCenter().j(bw1Var.ea);
                break;
            case 10:
                bw1Var.d9();
                break;
            case 11:
                hn1 hn1Var = new hn1(bw1Var, (byte) 9);
                if (t8d.A()) {
                    hn1Var.run();
                    break;
                } else {
                    wqa wqaVar = new wqa((Object) hn1Var, (byte) 20);
                    t8d.h.add(wqaVar);
                    pl.f3(wqaVar, 150L);
                    break;
                }
            case 12:
                bw1Var.W4();
                break;
            case 13:
                bw1Var.Hc(true);
                break;
            case 14:
                pl.e0(bw1Var.A0, new zm0((byte) 4));
                ku1 ku1Var = bw1Var.D0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    break;
                }
                break;
            case 15:
                pl.e0(bw1Var.A0, new zm0(b2));
                ku1 ku1Var2 = bw1Var.D0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    break;
                }
                break;
            case 16:
                bw1Var.dd();
                break;
            case 17:
                bw1Var.l5();
                break;
            case 18:
                bw1Var.h9();
                break;
            case 19:
                bw1Var.a0.n1();
                break;
            case 20:
                bw1 bw1Var2 = this.b;
                int i = bw1Var2.oc;
                if (i != 0) {
                    bw1Var2.k(i, bw1Var2.pc, bw1Var2.qc, bw1Var2.rc ? 1 : 0, bw1Var2.sc, bw1Var2.tc);
                    bw1Var2.oc = 0;
                    break;
                }
                break;
            case 21:
                if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    puc pucVar = bw1Var.K2;
                    if (pucVar == null) {
                        pu1 pu1Var = bw1Var.m1;
                        int indexOfChild = pu1Var.indexOfChild(bw1Var.U);
                        if (indexOfChild != -1) {
                            puc pucVar2 = new puc(bw1Var.getParentActivity());
                            bw1Var.K2 = pucVar2;
                            pucVar2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            bw1Var.K2.l(bw1Var.L);
                            pu1Var.addView(bw1Var.K2, indexOfChild + 1, j0f.e(-1, rt7.f2, 55));
                        }
                    } else if (pucVar.W) {
                    }
                    int childCount = bw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = bw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            puc pucVar3 = bw1Var.K2;
                            int[] iArr = (int[]) pucVar3.n1;
                            if (pucVar3.getParent() instanceof View) {
                                ld2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) pucVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > pl.M(80.0f)) {
                                    for (u89 u89Var : (u89[]) pucVar3.m1) {
                                        u89Var.J(0, false, false);
                                        u89Var.start();
                                    }
                                    pucVar3.x(pl.M(5.0f) + ld2Var.getChecksX() + (i3 - iArr[0]), f + ld2Var.getChecksY() + pl.M(6.0f), true);
                                    bw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                bw1Var.e9();
                break;
            case 23:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.mc != 5) {
                    ns1Var.n1();
                    break;
                }
                break;
            case 24:
                we2 we2Var = ((we2[]) bw1Var.c0.b)[0];
                gta gtaVar = we2Var.d;
                gta gtaVar2 = we2Var.e;
                bw1Var.U1 = !bw1Var.U1;
                gtaVar.setPivotX(0.0f);
                gtaVar2.setPivotX(0.0f);
                if (bw1Var.U1) {
                    gtaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    gtaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    gtaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    gtaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                pl.f3(bw1Var.V1, 6000L);
                break;
            case 25:
                c41.b0(bw1Var).I(R.raw.chats_infotip, ag6.M0(2131753275, null), ag6.M0(2131753276, null)).j();
                break;
            case 26:
                bw1Var.m5(false);
                break;
            case 27:
                bw1Var.H9();
                break;
            case 28:
                bw1Var.Q9();
                break;
            default:
                if (bw1Var.getUserConfig().p()) {
                    bw1Var.Kc = null;
                    bw1Var.Ad(true);
                    c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                    bw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    bw1Var.showDialog(new mr8((e) bw1Var, 3, true));
                    break;
                }
        }
    }
}
