// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        w02 w02Var;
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
                yx1 yx1Var = chatActivityEnterView.H3;
                ind b2 = ind.b(i, j, j, str, str2, 2, 0, yx1Var != null ? yx1Var.q7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.O1.P().l(b2) != null) {
                    ds0 ds0Var = chatActivityEnterView.p0;
                    if (ds0Var != null) {
                        ds0Var.setOpened(false);
                        break;
                    }
                } else if (!kj6.r(chatActivityEnterView.n0)) {
                    TLRPC.User a2 = pq7.v1(chatActivityEnterView.U).a2(Long.valueOf(chatActivityEnterView.I3));
                    String H1 = pq7.v1(chatActivityEnterView.U).H1(a2 != null ? a2.restriction_reason : null);
                    if (!TextUtils.isEmpty(H1)) {
                        pq7.v1(chatActivityEnterView.U);
                        pq7.k5(H1, yx1Var);
                        break;
                    } else {
                        sz0 sz0Var = new sz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        sz0Var.B(false);
                        sz0Var.F0 = true;
                        sz0Var.p0 = chatActivityEnterView.G3;
                        sz0Var.x(yx1Var, b2);
                        sz0Var.show();
                        ds0 ds0Var2 = chatActivityEnterView.p0;
                        if (ds0Var2 != null) {
                            ds0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    l31 l31Var = new l31();
                    l31Var.c = new my1(chatActivityEnterView, (byte) 14);
                    m31.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, l31Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !nnf.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                a22 a22Var = chatActivityEnterView.R3;
                if (a22Var != null) {
                    a22Var.H0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                e02 e02Var = chatActivityEnterView.N0;
                if (e02Var != null) {
                    e02Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.B1());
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
                fk7 fk7Var = chatActivityEnterView.P0;
                if (fk7Var != null) {
                    fk7Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                yx1 yx1Var2 = chatActivityEnterView.H3;
                if (yx1Var2 != null) {
                    yx1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                cn.g3(new my1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                g02 g02Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.p0();
                        chatActivityEnterView.Y6 = 0;
                        cn.r(g02Var);
                        cn.h3(g02Var, 150L);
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
                w02 w02Var2 = chatActivityEnterView.I0;
                if (w02Var2 != null) {
                    w02Var2.setText("");
                    break;
                }
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                w02 w02Var3 = chatActivityEnterView.I0;
                if (w02Var3 != null) {
                    w02Var3.setText("");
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
                ds0 ds0Var3 = chatActivityEnterView.p0;
                if (ds0Var3 != null) {
                    ds0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == lu3.J) {
                    lu3 lu3Var = chatActivityEnterView.B6;
                    long j2 = lu3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + lu3Var.a : 0L;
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
                if (!chatActivityEnterView.b3 && z && (w02Var = chatActivityEnterView.I0) != null) {
                    try {
                        w02Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                break;
        }
    }
}
