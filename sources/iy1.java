// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ iy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.L2();
                break;
            case 1:
                float f2 = ChatActivityEnterView.j9;
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 2:
            case 24:
                chatActivityEnterView.r2();
                break;
            case 3:
                float f3 = ChatActivityEnterView.j9;
                cm.E2(chatActivityEnterView.R);
                break;
            case 4:
                float f4 = ChatActivityEnterView.j9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.F0().v();
                    break;
                }
                break;
            case 5:
                float f5 = ChatActivityEnterView.j9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.r1();
                break;
            case 6:
                float f6 = ChatActivityEnterView.j9;
                d51.b0(chatActivityEnterView.H3).T(on6.M0(2131752686, null)).j();
                break;
            case 7:
                float f7 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.k7 != 0 && !chatActivityEnterView.x1()) {
                    chatActivityEnterView.P(true);
                    break;
                }
                break;
            case 8:
                float f8 = ChatActivityEnterView.j9;
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null) {
                    yz1Var.setText("");
                    break;
                }
                break;
            case 9:
                float f9 = ChatActivityEnterView.j9;
                yz1 yz1Var2 = chatActivityEnterView.I0;
                if (yz1Var2 != null) {
                    yz1Var2.setText("");
                }
                chatActivityEnterView.P(true);
                break;
            case 10:
                float f10 = ChatActivityEnterView.j9;
                zw1 zw1Var = chatActivityEnterView.H3;
                if (zw1Var == null || zw1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.i7 = null;
                break;
            case 11:
                float f11 = ChatActivityEnterView.j9;
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cm.g3(new ox1(chatActivityEnterView, (byte) 2), 120L);
                break;
            case 12:
                float f12 = ChatActivityEnterView.j9;
                ek.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new lz1(chatActivityEnterView), chatActivityEnterView.N4);
                break;
            case 13:
                float f13 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.H1(true, 2147483646, 0, 0L, true);
                ui7 ui7Var2 = chatActivityEnterView2.P0;
                if (ui7Var2 != null) {
                    ui7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
            case 14:
                float f14 = ChatActivityEnterView.j9;
                ui7 ui7Var3 = chatActivityEnterView.P0;
                if (ui7Var3 != null) {
                    ui7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                cm.g3(new ox1(chatActivityEnterView, (byte) 7), 600L);
                break;
            case 15:
                float f15 = ChatActivityEnterView.j9;
                ui7 ui7Var4 = chatActivityEnterView.P0;
                if (ui7Var4 != null) {
                    ui7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                qc.e(chatActivityEnterView.U, chatActivityEnterView.m(), null);
                chatActivityEnterView.r2();
                cm.g3(new ox1(chatActivityEnterView, (byte) 3), 320L);
                break;
            case 16:
                float f16 = ChatActivityEnterView.j9;
                zw1 zw1Var2 = chatActivityEnterView.H3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.w2;
                if (richMessage != null && chatActivityEnterView.I0 != null && zw1Var2 != null) {
                    ep7.s1(chatActivityEnterView.U);
                    boolean z = g31.a;
                    tw9 tw9Var = new tw9(richMessage);
                    tw9Var.e = true;
                    tw9Var.setResourceProvider(chatActivityEnterView.N4);
                    tw9Var.N = zw1Var2;
                    tw9Var.s = zw1Var2.X;
                    tw9Var.w = zw1Var2.d0;
                    tw9Var.P = new iy1(chatActivityEnterView, (byte) 22);
                    tw9Var.O = new iy1(chatActivityEnterView, (byte) 23);
                    zw1Var2.presentFragment(tw9Var);
                    break;
                }
                break;
            case 17:
                float f17 = ChatActivityEnterView.j9;
                zw1 zw1Var3 = chatActivityEnterView.H3;
                if (zw1Var3 != null) {
                    zw1Var3.showDialog(new m09((e) zw1Var3, 43, true));
                    break;
                }
                break;
            case 18:
                float f18 = ChatActivityEnterView.j9;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3) {
                    chatActivityEnterView.P(true);
                    break;
                }
                break;
            case 19:
                float f19 = ChatActivityEnterView.j9;
                chatActivityEnterView.o2(true, true);
                chatActivityEnterView.c0 = null;
                break;
            case 20:
                float f20 = ChatActivityEnterView.j9;
                chatActivityEnterView.u1();
                break;
            case 21:
                float f21 = ChatActivityEnterView.j9;
                chatActivityEnterView.B0(false);
                break;
            case 22:
                float f22 = ChatActivityEnterView.j9;
                yz1 yz1Var3 = chatActivityEnterView.I0;
                if (yz1Var3 != null) {
                    yz1Var3.setText("");
                    break;
                }
                break;
            case 23:
                float f23 = ChatActivityEnterView.j9;
                yz1 yz1Var4 = chatActivityEnterView.I0;
                if (yz1Var4 != null) {
                    yz1Var4.setText("");
                }
                chatActivityEnterView.P(true);
                break;
            case 25:
                float f24 = ChatActivityEnterView.j9;
                chatActivityEnterView.removeView(chatActivityEnterView.P);
                break;
            case 26:
                float f25 = ChatActivityEnterView.j9;
                chatActivityEnterView.H();
                break;
            case 27:
                float f26 = ChatActivityEnterView.j9;
                chatActivityEnterView.n();
                break;
            default:
                float f27 = ChatActivityEnterView.j9;
                chatActivityEnterView.s0();
                break;
        }
    }
}
