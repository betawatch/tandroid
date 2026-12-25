// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ky1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        u02 u02Var;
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
                if (!chatActivityEnterView.Q2 && chatActivityEnterView.G()) {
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
                cn.x1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                wx1 wx1Var = chatActivityEnterView.H3;
                amd b2 = amd.b(i, j, j, str, str2, 2, 0, wx1Var != null ? wx1Var.q7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b2) != null) {
                    cs0 cs0Var = chatActivityEnterView.p0;
                    if (cs0Var != null) {
                        cs0Var.setOpened(false);
                        break;
                    }
                } else if (!ij6.r(chatActivityEnterView.n0)) {
                    TLRPC.User b22 = cq7.w1(chatActivityEnterView.U).b2(Long.valueOf(chatActivityEnterView.I3));
                    String I1 = cq7.w1(chatActivityEnterView.U).I1(b22 != null ? b22.restriction_reason : null);
                    if (!TextUtils.isEmpty(I1)) {
                        cq7.w1(chatActivityEnterView.U);
                        cq7.l5(I1, wx1Var);
                        break;
                    } else {
                        rz0 rz0Var = new rz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        rz0Var.B(false);
                        rz0Var.F0 = true;
                        rz0Var.p0 = chatActivityEnterView.G3;
                        rz0Var.x(wx1Var, b2);
                        rz0Var.show();
                        cs0 cs0Var2 = chatActivityEnterView.p0;
                        if (cs0Var2 != null) {
                            cs0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    j31 j31Var = new j31();
                    j31Var.c = new ky1(chatActivityEnterView, (byte) 14);
                    k31.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, j31Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !fmf.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                y12 y12Var = chatActivityEnterView.R3;
                if (y12Var != null) {
                    y12Var.G0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                c02 c02Var = chatActivityEnterView.N0;
                if (c02Var != null) {
                    c02Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.B1());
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
                chatActivityEnterView.u3();
                break;
            case 11:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.N1();
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                qj7 qj7Var = chatActivityEnterView.P0;
                if (qj7Var != null) {
                    qj7Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                wx1 wx1Var2 = chatActivityEnterView.H3;
                if (wx1Var2 != null) {
                    wx1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                cn.g3(new ky1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                e02 e02Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.p0();
                        chatActivityEnterView.Y6 = 0;
                        cn.r(e02Var);
                        cn.h3(e02Var, 150L);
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
                u02 u02Var2 = chatActivityEnterView.I0;
                if (u02Var2 != null) {
                    u02Var2.setText("");
                    break;
                }
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                u02 u02Var3 = chatActivityEnterView.I0;
                if (u02Var3 != null) {
                    u02Var3.setText("");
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
                    cn.x1(chatActivityEnterView.I0);
                    break;
                }
                break;
            case 24:
                chatActivityEnterView.K1();
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                cs0 cs0Var3 = chatActivityEnterView.p0;
                if (cs0Var3 != null) {
                    cs0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == ju3.J) {
                    ju3 ju3Var = chatActivityEnterView.B6;
                    long j2 = ju3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + ju3Var.a : 0L;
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
                if (cn.S1()) {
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
                if (!chatActivityEnterView.b3 && z && (u02Var = chatActivityEnterView.I0) != null) {
                    try {
                        u02Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                break;
        }
    }
}
