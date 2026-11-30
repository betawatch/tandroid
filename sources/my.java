// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ my(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        fc2 fc2Var;
        a77 messageObject;
        byte b = this.a;
        byte b2 = 5;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Cc();
                break;
            case 1:
                cv1Var.Aa("");
                break;
            case 2:
                cv1Var.uc = true;
                cv1Var.ed(true);
                break;
            case 3:
                is1 is1Var = cv1Var.Qb;
                if (is1Var != null) {
                    is1Var.requestLayout();
                    break;
                }
                break;
            case 4:
                cv1Var.D9();
                break;
            case 5:
                cv1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                cv1Var.g8 = false;
                cv1Var.h8 = 0L;
                cv1Var.i8 = null;
                cv1Var.j8 = null;
                cv1Var.k8 = null;
                cv1Var.l8 = -1;
                cv1Var.f8 = false;
                cv1Var.Fd(false);
                cv1Var.n8 = null;
                break;
            case 6:
                FrameLayout.LayoutParams e = rwe.e(-1, -2, 87);
                e.bottomMargin = cv1Var.a0.getMeasuredHeight();
                cv1Var.m1.addView(cv1Var.N1, e);
                cv1Var.N1.setTranslationY(-hl.n);
                cv1Var.N1.p(0.0f, cv1Var.a0.getEmojiButton().getX() + hl.M(22.0f));
                cv1Var.N1.w();
                break;
            case 7:
                cv1Var.Vb(false, true);
                break;
            case 8:
                cv1Var.getNotificationCenter().j(cv1Var.ea);
                break;
            case 9:
                cv1Var.c9();
                break;
            case 10:
                jm1 jm1Var = new jm1(cv1Var, (byte) 13);
                if (z4d.A()) {
                    jm1Var.run();
                    break;
                } else {
                    mqa mqaVar = new mqa((Object) jm1Var, (byte) 18);
                    z4d.h.add(mqaVar);
                    hl.e3(mqaVar, 150L);
                    break;
                }
            case 11:
                cv1Var.V4();
                break;
            case 12:
                cv1Var.Ea(null, cv1Var.J8);
                cv1Var.J8 = null;
                break;
            case 13:
                hl.e0(cv1Var.A0, new bm0(b2));
                lt1 lt1Var = cv1Var.D0;
                if (lt1Var != null) {
                    lt1Var.J(true);
                    break;
                }
                break;
            case 14:
                hl.e0(cv1Var.A0, new bm0((byte) 4));
                lt1 lt1Var2 = cv1Var.D0;
                if (lt1Var2 != null) {
                    lt1Var2.J(false);
                    break;
                }
                break;
            case 15:
                cv1Var.bd();
                break;
            case 16:
                cv1Var.k5();
                break;
            case 17:
                cv1Var.a0.o1();
                break;
            case 18:
                cv1 cv1Var2 = this.b;
                int i = cv1Var2.jc;
                if (i != 0) {
                    cv1Var2.I(i, cv1Var2.kc, cv1Var2.mc ? 1 : 0, cv1Var2.oc, cv1Var2.lc, cv1Var2.nc);
                    cv1Var2.jc = 0;
                    break;
                }
                break;
            case 19:
                if (!cv1Var.A3 && cv1Var.A0 != null && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
                    arc arcVar = cv1Var.K2;
                    if (arcVar == null) {
                        qt1 qt1Var = cv1Var.m1;
                        int indexOfChild = qt1Var.indexOfChild(cv1Var.U);
                        if (indexOfChild != -1) {
                            arc arcVar2 = new arc(cv1Var.getParentActivity());
                            cv1Var.K2 = arcVar2;
                            arcVar2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            cv1Var.K2.l(cv1Var.L);
                            qt1Var.addView(cv1Var.K2, indexOfChild + 1, rwe.e(-1, lq7.f2, 55));
                        }
                    } else if (arcVar.W) {
                    }
                    int childCount = cv1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = cv1Var.A0.getChildAt(i2);
                        if ((childAt instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            arc arcVar3 = cv1Var.K2;
                            int[] iArr = (int[]) arcVar3.Z0;
                            if (arcVar3.getParent() instanceof View) {
                                fc2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) arcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > hl.M(80.0f)) {
                                    for (p59 p59Var : (p59[]) arcVar3.Y0) {
                                        p59Var.I(0, false, false);
                                        p59Var.start();
                                    }
                                    arcVar3.x(hl.M(5.0f) + fc2Var.getChecksX() + (i3 - iArr[0]), f + fc2Var.getChecksY() + hl.M(6.0f), true);
                                    cv1Var.getMessagesController().v4(0L, "NEWCOMER_TICKS");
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
                cv1Var.d9();
                break;
            case 21:
                cv1Var.g9();
                break;
            case 22:
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null && cv1Var.hc != 5) {
                    pr1Var.o1();
                    break;
                }
                break;
            case 23:
                pd2 pd2Var = ((pd2[]) cv1Var.c0.b)[0];
                xpa xpaVar = pd2Var.d;
                xpa xpaVar2 = pd2Var.e;
                cv1Var.U1 = !cv1Var.U1;
                xpaVar.setPivotX(0.0f);
                xpaVar2.setPivotX(0.0f);
                if (cv1Var.U1) {
                    xpaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    xpaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    xpaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    xpaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                hl.e3(cv1Var.V1, 6000L);
                break;
            case 24:
                e31.b0(cv1Var).I(R.raw.chats_infotip, xd6.M0(2131753275, null), xd6.M0(2131753276, null)).j();
                break;
            case 25:
                cv1Var.l5(false);
                break;
            case 26:
                cv1Var.P9();
                break;
            case 27:
                if (cv1Var.getUserConfig().p()) {
                    cv1Var.Fc = null;
                    cv1Var.yd(true);
                    e31.b0(cv1Var).c(xd6.M0(2131754481, null)).j();
                    cv1Var.getMessagesController().n0(true);
                    break;
                } else {
                    cv1Var.showDialog(new io8((e) cv1Var, 3, true));
                    break;
                }
            case 28:
                hl.C2(cv1Var.Z0);
                break;
            default:
                cv1Var.G9();
                break;
        }
    }
}
