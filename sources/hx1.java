// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ hx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
            case 23:
                chatActivityEnterView.o2();
                break;
            case 2:
                int i2 = ChatActivityEnterView.Y7;
                pl.D2(chatActivityEnterView.O);
                break;
            case 3:
                int i3 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.D0().t();
                    break;
                }
                break;
            case 4:
                int i4 = ChatActivityEnterView.Y7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                break;
            case 5:
                int i5 = ChatActivityEnterView.Y7;
                c41.b0(chatActivityEnterView.E3).T(ag6.M0(2131752684, null)).j();
                break;
            case 6:
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.l7 != 0 && !chatActivityEnterView.u1()) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 7:
                int i7 = ChatActivityEnterView.Y7;
                vy1 vy1Var = chatActivityEnterView.F0;
                if (vy1Var != null) {
                    vy1Var.setText("");
                    break;
                }
                break;
            case 8:
                int i8 = ChatActivityEnterView.Y7;
                vy1 vy1Var2 = chatActivityEnterView.F0;
                if (vy1Var2 != null) {
                    vy1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 9:
                int i9 = ChatActivityEnterView.Y7;
                bw1 bw1Var = chatActivityEnterView.E3;
                if (bw1Var == null || bw1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.j7 = null;
                break;
            case 10:
                int i10 = ChatActivityEnterView.Y7;
                eb7 eb7Var = chatActivityEnterView.M0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                pl.f3(new ow1(chatActivityEnterView, b2), 120L);
                break;
            case 11:
                int i11 = ChatActivityEnterView.Y7;
                rj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new hy1(chatActivityEnterView), chatActivityEnterView.K4);
                break;
            case 12:
                int i12 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.E1(true, 2147483646, 0, 0L, true);
                eb7 eb7Var2 = chatActivityEnterView2.M0;
                if (eb7Var2 != null) {
                    eb7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
            case 13:
                int i13 = ChatActivityEnterView.Y7;
                eb7 eb7Var3 = chatActivityEnterView.M0;
                if (eb7Var3 != null) {
                    eb7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                pl.f3(new ow1(chatActivityEnterView, (byte) 6), 600L);
                break;
            case 14:
                int i14 = ChatActivityEnterView.Y7;
                eb7 eb7Var4 = chatActivityEnterView.M0;
                if (eb7Var4 != null) {
                    eb7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                nc.e(chatActivityEnterView.R, chatActivityEnterView.l(), null);
                chatActivityEnterView.o2();
                pl.f3(new ow1(chatActivityEnterView, (byte) 2), 320L);
                break;
            case 15:
                int i15 = ChatActivityEnterView.Y7;
                bw1 bw1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && bw1Var2 != null) {
                    kh7.s1(chatActivityEnterView.R);
                    boolean z = e21.a;
                    nn9 nn9Var = new nn9(richMessage);
                    nn9Var.e = true;
                    nn9Var.setResourceProvider(chatActivityEnterView.K4);
                    nn9Var.K = bw1Var2;
                    nn9Var.s = bw1Var2.U;
                    nn9Var.w = bw1Var2.a0;
                    nn9Var.M = new hx1(chatActivityEnterView, (byte) 21);
                    nn9Var.L = new hx1(chatActivityEnterView, (byte) 22);
                    bw1Var2.presentFragment(nn9Var);
                    break;
                }
                break;
            case 16:
                int i16 = ChatActivityEnterView.Y7;
                bw1 bw1Var3 = chatActivityEnterView.E3;
                if (bw1Var3 != null) {
                    bw1Var3.showDialog(new mr8((e) bw1Var3, 43, true));
                    break;
                }
                break;
            case 17:
                int i17 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 18:
                int i18 = ChatActivityEnterView.Y7;
                chatActivityEnterView.l2(true, true);
                chatActivityEnterView.W = null;
                break;
            case 19:
                int i19 = ChatActivityEnterView.Y7;
                chatActivityEnterView.r1();
                break;
            case 20:
                int i20 = ChatActivityEnterView.Y7;
                chatActivityEnterView.z0(false);
                break;
            case 21:
                int i21 = ChatActivityEnterView.Y7;
                vy1 vy1Var3 = chatActivityEnterView.F0;
                if (vy1Var3 != null) {
                    vy1Var3.setText("");
                    break;
                }
                break;
            case 22:
                int i22 = ChatActivityEnterView.Y7;
                vy1 vy1Var4 = chatActivityEnterView.F0;
                if (vy1Var4 != null) {
                    vy1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 24:
                int i23 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                break;
            case 25:
                int i24 = ChatActivityEnterView.Y7;
                chatActivityEnterView.H();
                break;
            case 26:
                int i25 = ChatActivityEnterView.Y7;
                chatActivityEnterView.m();
                break;
            default:
                int i26 = ChatActivityEnterView.Y7;
                chatActivityEnterView.s0();
                break;
        }
    }
}
