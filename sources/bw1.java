// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ bw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        if (r5.getVisibility() == 0) goto L30;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cc ccVar;
        iy1 iy1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.p1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.m1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.X7;
                chatActivityEnterView.f2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.X7;
                gl.u1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                ov1 ov1Var = chatActivityEnterView.E3;
                z4d b2 = z4d.b(i5, j, j, str, str2, 2, 0, ov1Var != null ? ov1Var.j7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b2) != null) {
                    pp0 pp0Var = chatActivityEnterView.m0;
                    if (pp0Var != null) {
                        pp0Var.setOpened(false);
                        break;
                    }
                } else if (!i96.q(chatActivityEnterView.k0)) {
                    TLRPC.User X1 = fg7.s1(chatActivityEnterView.R).X1(Long.valueOf(chatActivityEnterView.F3));
                    String E1 = fg7.s1(chatActivityEnterView.R).E1(X1 != null ? X1.restriction_reason : null);
                    if (!TextUtils.isEmpty(E1)) {
                        fg7.s1(chatActivityEnterView.R);
                        fg7.f5(E1, ov1Var);
                        break;
                    } else {
                        ix0 ix0Var = new ix0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        ix0Var.B(false);
                        ix0Var.C0 = true;
                        ix0Var.m0 = chatActivityEnterView.D3;
                        ix0Var.x(ov1Var, b2);
                        ix0Var.show();
                        pp0 pp0Var2 = chatActivityEnterView.m0;
                        if (pp0Var2 != null) {
                            pp0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    x01 x01Var = new x01();
                    x01Var.c = new bw1(chatActivityEnterView, (byte) 15);
                    y01.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, x01Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.m0 != null && !s4f.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.X7;
                qx1 qx1Var = chatActivityEnterView.K0;
                if (qx1Var != null) {
                    qx1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.v1());
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.X7;
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    mz1Var.O0();
                    break;
                }
                break;
            case 7:
                int i9 = ChatActivityEnterView.X7;
                z97 z97Var = chatActivityEnterView.M0;
                if (z97Var != null) {
                    z97Var.f(chatActivityEnterView.o6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 8:
                int i10 = ChatActivityEnterView.X7;
                chatActivityEnterView.A0(true);
                break;
            case 9:
                int i11 = ChatActivityEnterView.X7;
                chatActivityEnterView.Q2();
                break;
            case 10:
                int i12 = ChatActivityEnterView.X7;
                chatActivityEnterView.H1();
                break;
            case 11:
                int i13 = ChatActivityEnterView.X7;
                sx1 sx1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.Y6 = 0;
                        gl.r(sx1Var);
                        gl.e3(sx1Var, 150L);
                        break;
                    }
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.X7;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.X7;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 14:
                int i16 = ChatActivityEnterView.X7;
                ov1 ov1Var2 = chatActivityEnterView.E3;
                if (ov1Var2 != null) {
                    ov1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.X7;
                gl.d3(new bw1(chatActivityEnterView, (byte) 22));
                break;
            case 16:
                int i18 = ChatActivityEnterView.X7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.X7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 18:
                int i20 = ChatActivityEnterView.X7;
                iy1 iy1Var2 = chatActivityEnterView.F0;
                if (iy1Var2 != null) {
                    iy1Var2.setText("");
                    break;
                }
                break;
            case 19:
                int i21 = ChatActivityEnterView.X7;
                iy1 iy1Var3 = chatActivityEnterView.F0;
                if (iy1Var3 != null) {
                    iy1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 20:
                int i22 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.B6 && (ccVar = chatActivityEnterView.y6) != null) {
                    ccVar.e(false);
                    break;
                }
                break;
            case 21:
                chatActivityEnterView.E1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.X7;
                pp0 pp0Var3 = chatActivityEnterView.m0;
                if (pp0Var3 != null) {
                    pp0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.G1 == yo3.J) {
                    yo3 yo3Var = chatActivityEnterView.z6;
                    long j2 = yo3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + yo3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.X7;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.X7;
                chatActivityEnterView.H2 = null;
                if (gl.P1()) {
                    Activity activity = chatActivityEnterView.D3;
                    if (activity instanceof LaunchActivity) {
                        ActionBarLayout actionBarLayout = ((LaunchActivity) activity).q0;
                        ViewGroup view = actionBarLayout != null ? actionBarLayout.getView() : null;
                        if (view != null) {
                            break;
                        }
                    }
                }
                z = true;
                if (!chatActivityEnterView.Y2 && z && (iy1Var = chatActivityEnterView.F0) != null) {
                    try {
                        iy1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.X7;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null) {
                    if (chatActivityEnterView.I7 == null) {
                        bz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.X7;
                ov1 ov1Var3 = chatActivityEnterView.E3;
                if (ov1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.D2(ov1Var3.e, ov1Var3.t8);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.X7;
                chatActivityEnterView.L2();
                break;
        }
    }
}
