// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ fy1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        qd qdVar;
        p02 p02Var;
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
                an.x1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                rx1 rx1Var = chatActivityEnterView.H3;
                o6f b2 = o6f.b(i, j, j, str, str2, 2, 0, rx1Var != null ? rx1Var.t7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b2) != null) {
                    yr0 yr0Var = chatActivityEnterView.p0;
                    if (yr0Var != null) {
                        yr0Var.setOpened(false);
                        break;
                    }
                } else if (!ej6.r(chatActivityEnterView.n0)) {
                    TLRPC.User b22 = kq7.w1(chatActivityEnterView.U).b2(Long.valueOf(chatActivityEnterView.I3));
                    String I1 = kq7.w1(chatActivityEnterView.U).I1(b22 != null ? b22.restriction_reason : null);
                    if (!TextUtils.isEmpty(I1)) {
                        kq7.w1(chatActivityEnterView.U);
                        kq7.m5(I1, rx1Var);
                        break;
                    } else {
                        nz0 nz0Var = new nz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        nz0Var.B(false);
                        nz0Var.F0 = true;
                        nz0Var.p0 = chatActivityEnterView.G3;
                        nz0Var.x(rx1Var, b2);
                        nz0Var.show();
                        yr0 yr0Var2 = chatActivityEnterView.p0;
                        if (yr0Var2 != null) {
                            yr0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    f31 f31Var = new f31();
                    f31Var.c = new fy1(chatActivityEnterView, (byte) 14);
                    g31.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, f31Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !y6h.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                t12 t12Var = chatActivityEnterView.R3;
                if (t12Var != null) {
                    t12Var.F0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                xz1 xz1Var = chatActivityEnterView.N0;
                if (xz1Var != null) {
                    xz1Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.B1());
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(true);
                break;
            case 9:
                float f10 = ChatActivityEnterView.s9;
                chatActivityEnterView.R(true);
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
                vj7 vj7Var = chatActivityEnterView.P0;
                if (vj7Var != null) {
                    vj7Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                rx1 rx1Var2 = chatActivityEnterView.H3;
                if (rx1Var2 != null) {
                    rx1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                an.h3(new fy1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                zz1 zz1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.q0();
                        chatActivityEnterView.Y6 = 0;
                        an.r(zz1Var);
                        an.i3(zz1Var, 150L);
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
                p02 p02Var2 = chatActivityEnterView.I0;
                if (p02Var2 != null) {
                    p02Var2.setText("");
                    break;
                }
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                p02 p02Var3 = chatActivityEnterView.I0;
                if (p02Var3 != null) {
                    p02Var3.setText("");
                }
                chatActivityEnterView.R(true);
                break;
            case 22:
                float f23 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.D6 && (qdVar = chatActivityEnterView.A6) != null) {
                    qdVar.e(false);
                    break;
                }
                break;
            case 23:
                float f24 = ChatActivityEnterView.s9;
                chatActivityEnterView.k7 = false;
                if (chatActivityEnterView.I0 != null && chatActivityEnterView.W0()) {
                    an.x1(chatActivityEnterView.I0);
                    break;
                }
                break;
            case 24:
                chatActivityEnterView.K1();
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                yr0 yr0Var3 = chatActivityEnterView.p0;
                if (yr0Var3 != null) {
                    yr0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == fu3.J) {
                    fu3 fu3Var = chatActivityEnterView.B6;
                    long j2 = fu3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + fu3Var.a : 0L;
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
                if (an.S1()) {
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
                if (!chatActivityEnterView.b3 && z && (p02Var = chatActivityEnterView.I0) != null) {
                    try {
                        p02Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                break;
        }
    }
}
