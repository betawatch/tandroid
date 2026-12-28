// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ lw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        md mdVar;
        uy1 uy1Var;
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
                chatActivityEnterView.v1();
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.s1();
                    break;
                }
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(false);
                break;
            case 4:
                float f5 = ChatActivityEnterView.s9;
                nm.x1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                yv1 yv1Var = chatActivityEnterView.H3;
                zwf b2 = zwf.b(i, j, j, str, str2, 2, 0, yv1Var != null ? yv1Var.t7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b2) != null) {
                    ar0 ar0Var = chatActivityEnterView.p0;
                    if (ar0Var != null) {
                        ar0Var.setOpened(false);
                        break;
                    }
                } else if (!zc6.r(chatActivityEnterView.n0)) {
                    qzc b22 = gj7.w1(chatActivityEnterView.U).b2(Long.valueOf(chatActivityEnterView.I3));
                    String I1 = gj7.w1(chatActivityEnterView.U).I1(b22 != null ? b22.restriction_reason : null);
                    if (!TextUtils.isEmpty(I1)) {
                        gj7.w1(chatActivityEnterView.U);
                        gj7.m5(I1, yv1Var);
                        break;
                    } else {
                        ny0 ny0Var = new ny0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        ny0Var.B(false);
                        ny0Var.F0 = true;
                        ny0Var.p0 = chatActivityEnterView.G3;
                        ny0Var.x(yv1Var, b2);
                        ny0Var.show();
                        ar0 ar0Var2 = chatActivityEnterView.p0;
                        if (ar0Var2 != null) {
                            ar0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    d21 d21Var = new d21();
                    d21Var.c = new lw1(chatActivityEnterView, (byte) 14);
                    e21.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, d21Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !nxh.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                yz1 yz1Var = chatActivityEnterView.R3;
                if (yz1Var != null) {
                    yz1Var.z0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                cy1 cy1Var = chatActivityEnterView.N0;
                if (cy1Var != null) {
                    cy1Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.B1());
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(true);
                break;
            case 9:
                float f10 = ChatActivityEnterView.s9;
                chatActivityEnterView.Q(true);
                break;
            case 10:
                float f11 = ChatActivityEnterView.s9;
                chatActivityEnterView.t3();
                break;
            case 11:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.N1();
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                vc7 vc7Var = chatActivityEnterView.P0;
                if (vc7Var != null) {
                    vc7Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                yv1 yv1Var2 = chatActivityEnterView.H3;
                if (yv1Var2 != null) {
                    yv1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                nm.h3(new lw1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                ey1 ey1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.q0();
                        chatActivityEnterView.Y6 = 0;
                        nm.r(ey1Var);
                        nm.i3(ey1Var, 150L);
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
                chatActivityEnterView.t0.callOnClick();
                break;
            case 19:
                float f20 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 20:
                float f21 = ChatActivityEnterView.s9;
                uy1 uy1Var2 = chatActivityEnterView.I0;
                if (uy1Var2 != null) {
                    uy1Var2.setText("");
                    break;
                }
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                uy1 uy1Var3 = chatActivityEnterView.I0;
                if (uy1Var3 != null) {
                    uy1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 22:
                float f23 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.D6 && (mdVar = chatActivityEnterView.A6) != null) {
                    mdVar.e(false);
                    break;
                }
                break;
            case 23:
                float f24 = ChatActivityEnterView.s9;
                chatActivityEnterView.k7 = false;
                if (chatActivityEnterView.I0 != null && chatActivityEnterView.W0()) {
                    nm.x1(chatActivityEnterView.I0);
                    break;
                }
                break;
            case 24:
                chatActivityEnterView.K1();
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                ar0 ar0Var3 = chatActivityEnterView.p0;
                if (ar0Var3 != null) {
                    ar0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == er3.J) {
                    er3 er3Var = chatActivityEnterView.B6;
                    long j2 = er3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + er3Var.a : 0L;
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
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            default:
                float f29 = ChatActivityEnterView.s9;
                chatActivityEnterView.K2 = null;
                if (nm.S1()) {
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
                if (!chatActivityEnterView.b3 && z && (uy1Var = chatActivityEnterView.I0) != null) {
                    try {
                        uy1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                break;
        }
    }
}
