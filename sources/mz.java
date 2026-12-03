// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ mz(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        md2 md2Var;
        u87 messageObject;
        byte b = this.a;
        byte b2 = 5;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.Cc();
                break;
            case 1:
                cw1Var.Ba("");
                break;
            case 2:
                cw1Var.uc = true;
                cw1Var.fd(true);
                break;
            case 3:
                it1 it1Var = cw1Var.Qb;
                if (it1Var != null) {
                    it1Var.requestLayout();
                    break;
                }
                break;
            case 4:
                FrameLayout.LayoutParams e = sye.e(-1, -2, 87);
                e.bottomMargin = cw1Var.a0.getMeasuredHeight();
                cw1Var.m1.addView(cw1Var.N1, e);
                cw1Var.N1.setTranslationY(-pl.n);
                cw1Var.N1.p(0.0f, cw1Var.a0.getEmojiButton().getX() + pl.M(22.0f));
                cw1Var.N1.w();
                break;
            case 5:
                cw1Var.Wb(false, true);
                break;
            case 6:
                cw1Var.E9();
                break;
            case 7:
                cw1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                cw1Var.g8 = false;
                cw1Var.h8 = 0L;
                cw1Var.i8 = null;
                cw1Var.j8 = null;
                cw1Var.k8 = null;
                cw1Var.l8 = -1;
                cw1Var.f8 = false;
                cw1Var.Gd(false);
                cw1Var.n8 = null;
                break;
            case 8:
                pl.D2(cw1Var.Z0);
                break;
            case 9:
                cw1Var.getNotificationCenter().j(cw1Var.ea);
                break;
            case 10:
                cw1Var.d9();
                break;
            case 11:
                jn1 jn1Var = new jn1(cw1Var, (byte) 17);
                if (c7d.A()) {
                    jn1Var.run();
                    break;
                } else {
                    ppa ppaVar = new ppa((Object) jn1Var, (byte) 20);
                    c7d.h.add(ppaVar);
                    pl.f3(ppaVar, 150L);
                    break;
                }
            case 12:
                cw1Var.Fa(null, cw1Var.J8);
                cw1Var.J8 = null;
                break;
            case 13:
                cw1Var.W4();
                break;
            case 14:
                pl.e0(cw1Var.A0, new zm0(b2));
                lu1 lu1Var = cw1Var.D0;
                if (lu1Var != null) {
                    lu1Var.J(true);
                    break;
                }
                break;
            case 15:
                pl.e0(cw1Var.A0, new zm0((byte) 4));
                lu1 lu1Var2 = cw1Var.D0;
                if (lu1Var2 != null) {
                    lu1Var2.J(false);
                    break;
                }
                break;
            case 16:
                cw1Var.cd();
                break;
            case 17:
                cw1Var.l5();
                break;
            case 18:
                cw1Var.a0.n1();
                break;
            case 19:
                cw1 cw1Var2 = this.b;
                int i = cw1Var2.jc;
                if (i != 0) {
                    cw1Var2.k(i, cw1Var2.kc, cw1Var2.lc, cw1Var2.mc ? 1 : 0, cw1Var2.nc, cw1Var2.oc);
                    cw1Var2.jc = 0;
                    break;
                }
                break;
            case 20:
                if (!cw1Var.A3 && cw1Var.A0 != null && cw1Var.getParentActivity() != null && cw1Var.fragmentView != null) {
                    atc atcVar = cw1Var.K2;
                    if (atcVar == null) {
                        qu1 qu1Var = cw1Var.m1;
                        int indexOfChild = qu1Var.indexOfChild(cw1Var.U);
                        if (indexOfChild != -1) {
                            atc atcVar2 = new atc(cw1Var.getParentActivity());
                            cw1Var.K2 = atcVar2;
                            atcVar2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            cw1Var.K2.l(cw1Var.L);
                            qu1Var.addView(cw1Var.K2, indexOfChild + 1, sye.e(-1, es7.f2, 55));
                        }
                    } else if (atcVar.W) {
                    }
                    int childCount = cw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = cw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof md2) && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            atc atcVar3 = cw1Var.K2;
                            int[] iArr = (int[]) atcVar3.Z0;
                            if (atcVar3.getParent() instanceof View) {
                                md2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) atcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > pl.M(80.0f)) {
                                    for (l79 l79Var : (l79[]) atcVar3.Y0) {
                                        l79Var.J(0, false, false);
                                        l79Var.start();
                                    }
                                    atcVar3.x(pl.M(5.0f) + md2Var.getChecksX() + (i3 - iArr[0]), f + md2Var.getChecksY() + pl.M(6.0f), true);
                                    cw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
            case 21:
                cw1Var.h9();
                break;
            case 22:
                cw1Var.e9();
                break;
            case 23:
                os1 os1Var = cw1Var.a0;
                if (os1Var != null && cw1Var.hc != 5) {
                    os1Var.n1();
                    break;
                }
                break;
            case 24:
                xe2 xe2Var = ((xe2[]) cw1Var.c0.b)[0];
                ura uraVar = xe2Var.d;
                ura uraVar2 = xe2Var.e;
                cw1Var.U1 = !cw1Var.U1;
                uraVar.setPivotX(0.0f);
                uraVar2.setPivotX(0.0f);
                if (cw1Var.U1) {
                    uraVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    uraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    uraVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    uraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                pl.f3(cw1Var.V1, 6000L);
                break;
            case 25:
                c41.b0(cw1Var).I(R.raw.chats_infotip, qf6.M0(2131753275, null), qf6.M0(2131753276, null)).j();
                break;
            case 26:
                cw1Var.m5(false);
                break;
            case 27:
                cw1Var.Q9();
                break;
            case 28:
                if (cw1Var.getUserConfig().p()) {
                    cw1Var.Fc = null;
                    cw1Var.zd(true);
                    c41.b0(cw1Var).c(qf6.M0(2131754481, null)).j();
                    cw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    cw1Var.showDialog(new dq8((e) cw1Var, 3, true));
                    break;
                }
            default:
                cw1Var.H9();
                break;
        }
    }
}
