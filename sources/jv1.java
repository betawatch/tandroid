// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ jv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r5.getVisibility() == 0) goto L15;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        od odVar;
        ux1 ux1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(chatActivityEnterView.P);
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.w1();
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.t1();
                    break;
                }
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(false);
                break;
            case 4:
                float f5 = ChatActivityEnterView.s9;
                pm.x1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                wu1 wu1Var = chatActivityEnterView.H3;
                m8g b2 = m8g.b(i, j, j, str, str2, 2, 0, wu1Var != null ? wu1Var.t7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b2) != null) {
                    sq0 sq0Var = chatActivityEnterView.p0;
                    if (sq0Var != null) {
                        sq0Var.setOpened(false);
                        break;
                    }
                } else if (!p96.r(chatActivityEnterView.n0)) {
                    s8d b22 = gg7.w1(chatActivityEnterView.U).b2(Long.valueOf(chatActivityEnterView.I3));
                    String I1 = gg7.w1(chatActivityEnterView.U).I1(b22 != null ? b22.restriction_reason : null);
                    if (!TextUtils.isEmpty(I1)) {
                        gg7.w1(chatActivityEnterView.U);
                        gg7.k5(I1, wu1Var);
                        break;
                    } else {
                        cy0 cy0Var = new cy0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        cy0Var.B(false);
                        cy0Var.F0 = true;
                        cy0Var.p0 = chatActivityEnterView.G3;
                        cy0Var.x(wu1Var, b2);
                        cy0Var.show();
                        sq0 sq0Var2 = chatActivityEnterView.p0;
                        if (sq0Var2 != null) {
                            sq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    t11 t11Var = new t11();
                    t11Var.c = new jv1(chatActivityEnterView, (byte) 14);
                    j4h.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, t11Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !i9i.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.z0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                cx1 cx1Var = chatActivityEnterView.N0;
                if (cx1Var != null) {
                    cx1Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.C1());
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                chatActivityEnterView.B0(true);
                break;
            case 9:
                float f10 = ChatActivityEnterView.s9;
                chatActivityEnterView.R(true);
                break;
            case 10:
                float f11 = ChatActivityEnterView.s9;
                chatActivityEnterView.v3();
                break;
            case 11:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.O1();
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                w97 w97Var = chatActivityEnterView.P0;
                if (w97Var != null) {
                    w97Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                wu1 wu1Var2 = chatActivityEnterView.H3;
                if (wu1Var2 != null) {
                    wu1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                pm.h3(new jv1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                ex1 ex1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.p0();
                        chatActivityEnterView.Y6 = 0;
                        pm.r(ex1Var);
                        pm.i3(ex1Var, 150L);
                        break;
                    }
                }
                break;
            case 16:
                float f17 = ChatActivityEnterView.s9;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 17:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 18:
                float f19 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.D6 && (odVar = chatActivityEnterView.A6) != null) {
                    odVar.e(false);
                    break;
                }
                break;
            case 19:
                float f20 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 20:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                ux1 ux1Var2 = chatActivityEnterView.I0;
                if (ux1Var2 != null) {
                    ux1Var2.setText("");
                    break;
                }
                break;
            case 22:
                float f23 = ChatActivityEnterView.s9;
                ux1 ux1Var3 = chatActivityEnterView.I0;
                if (ux1Var3 != null) {
                    ux1Var3.setText("");
                }
                chatActivityEnterView.R(true);
                break;
            case 23:
                float f24 = ChatActivityEnterView.s9;
                chatActivityEnterView.k7 = false;
                if (chatActivityEnterView.I0 != null && chatActivityEnterView.X0()) {
                    pm.x1(chatActivityEnterView.I0);
                    break;
                }
                break;
            case 24:
                chatActivityEnterView.L1();
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                sq0 sq0Var3 = chatActivityEnterView.p0;
                if (sq0Var3 != null) {
                    sq0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == pp3.J) {
                    pp3 pp3Var = chatActivityEnterView.B6;
                    long j2 = pp3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + pp3Var.a : 0L;
                    break;
                }
                break;
            case 27:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 28:
                float f28 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2) {
                    chatActivityEnterView.R(true);
                    break;
                }
                break;
            default:
                float f29 = ChatActivityEnterView.s9;
                chatActivityEnterView.K2 = null;
                if (pm.S1()) {
                    Activity activity = chatActivityEnterView.G3;
                    if (activity instanceof LaunchActivity) {
                        ActionBarLayout actionBarLayout = ((LaunchActivity) activity).t0;
                        ViewGroup view = actionBarLayout != null ? actionBarLayout.getView() : null;
                        if (view != null) {
                            break;
                        }
                    }
                }
                z = true;
                if (!chatActivityEnterView.b3 && z && (ux1Var = chatActivityEnterView.I0) != null) {
                    try {
                        ux1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                break;
        }
    }
}
