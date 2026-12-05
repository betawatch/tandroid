// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ow1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        lc lcVar;
        vy1 vy1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.E()) {
                    chatActivityEnterView.l1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.d2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.Y7;
                pl.v1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                bw1 bw1Var = chatActivityEnterView.E3;
                m7d b2 = m7d.b(i5, j, j, str, str2, 2, 0, bw1Var != null ? bw1Var.j7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b2) != null) {
                    cq0 cq0Var = chatActivityEnterView.m0;
                    if (cq0Var != null) {
                        cq0Var.setOpened(false);
                        break;
                    }
                } else if (!na6.q(chatActivityEnterView.k0)) {
                    TLRPC.User X1 = kh7.s1(chatActivityEnterView.R).X1(Long.valueOf(chatActivityEnterView.F3));
                    String E1 = kh7.s1(chatActivityEnterView.R).E1(X1 != null ? X1.restriction_reason : null);
                    if (!TextUtils.isEmpty(E1)) {
                        kh7.s1(chatActivityEnterView.R);
                        kh7.g5(E1, bw1Var);
                        break;
                    } else {
                        vx0 vx0Var = new vx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        vx0Var.B(false);
                        vx0Var.C0 = true;
                        vx0Var.m0 = chatActivityEnterView.D3;
                        vx0Var.x(bw1Var, b2);
                        vx0Var.show();
                        cq0 cq0Var2 = chatActivityEnterView.m0;
                        if (cq0Var2 != null) {
                            cq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    k11 k11Var = new k11();
                    k11Var.c = new ow1(chatActivityEnterView, (byte) 15);
                    l11.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, k11Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.m0 != null && !j7f.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.Y7;
                dy1 dy1Var = chatActivityEnterView.K0;
                if (dy1Var != null) {
                    dy1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.u1());
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.Y7;
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.V0();
                    break;
                }
                break;
            case 7:
                int i9 = ChatActivityEnterView.Y7;
                eb7 eb7Var = chatActivityEnterView.M0;
                if (eb7Var != null) {
                    eb7Var.f(chatActivityEnterView.p6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 8:
                int i10 = ChatActivityEnterView.Y7;
                chatActivityEnterView.z0(true);
                break;
            case 9:
                int i11 = ChatActivityEnterView.Y7;
                chatActivityEnterView.N2();
                break;
            case 10:
                int i12 = ChatActivityEnterView.Y7;
                chatActivityEnterView.G1();
                break;
            case 11:
                int i13 = ChatActivityEnterView.Y7;
                fy1 fy1Var = chatActivityEnterView.b7;
                if (chatActivityEnterView.X6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.X6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.Z6 = 0;
                        pl.r(fy1Var);
                        pl.f3(fy1Var, 150L);
                        break;
                    }
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.Y7;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.Y7;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 14:
                int i16 = ChatActivityEnterView.Y7;
                bw1 bw1Var2 = chatActivityEnterView.E3;
                if (bw1Var2 != null) {
                    bw1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.Y7;
                pl.e3(new ow1(chatActivityEnterView, (byte) 22));
                break;
            case 16:
                int i18 = ChatActivityEnterView.Y7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.Y7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 18:
                int i20 = ChatActivityEnterView.Y7;
                vy1 vy1Var2 = chatActivityEnterView.F0;
                if (vy1Var2 != null) {
                    vy1Var2.setText("");
                    break;
                }
                break;
            case 19:
                int i21 = ChatActivityEnterView.Y7;
                vy1 vy1Var3 = chatActivityEnterView.F0;
                if (vy1Var3 != null) {
                    vy1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 20:
                int i22 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.C6 && (lcVar = chatActivityEnterView.z6) != null) {
                    lcVar.e(false);
                    break;
                }
                break;
            case 21:
                chatActivityEnterView.D1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.Y7;
                cq0 cq0Var3 = chatActivityEnterView.m0;
                if (cq0Var3 != null) {
                    cq0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.G1 == tp3.J) {
                    tp3 tp3Var = chatActivityEnterView.A6;
                    long j2 = tp3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + tp3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.Y7;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.Y7;
                chatActivityEnterView.H2 = null;
                if (pl.Q1()) {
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
                if (!chatActivityEnterView.Y2 && z && (vy1Var = chatActivityEnterView.F0) != null) {
                    try {
                        vy1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.Y7;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        oz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.Y7;
                bw1 bw1Var3 = chatActivityEnterView.E3;
                if (bw1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.A2(bw1Var3.e, bw1Var3.t8);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.Y7;
                chatActivityEnterView.I2();
                break;
        }
    }
}
