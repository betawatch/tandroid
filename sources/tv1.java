// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                ay1 ay1Var = chatActivityEnterView.Y0;
                if (ay1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        ay1Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    break;
                }
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                ku1 ku1Var = chatActivityEnterView.H3;
                if (ku1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.K2(ku1Var.e, ku1Var.z8);
                    break;
                }
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.T2();
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                iy1 iy1Var = chatActivityEnterView.R3;
                if (iy1Var != null) {
                    iy1Var.B(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 4:
            case 26:
                chatActivityEnterView.y2();
                break;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                pm.F2(chatActivityEnterView.R);
                break;
            case 6:
                float f6 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.G0().w();
                    break;
                }
                break;
            case 7:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.w1();
                break;
            case 8:
                float f8 = ChatActivityEnterView.s9;
                d41.b0(chatActivityEnterView.H3).T(md6.M0(2131752654, null)).j();
                break;
            case 9:
                float f9 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.C1()) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 10:
                float f10 = ChatActivityEnterView.s9;
                hx1 hx1Var = chatActivityEnterView.I0;
                if (hx1Var != null) {
                    hx1Var.setText("");
                    break;
                }
                break;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                hx1 hx1Var2 = chatActivityEnterView.I0;
                if (hx1Var2 != null) {
                    hx1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                ku1 ku1Var2 = chatActivityEnterView.H3;
                if (ku1Var2 == null || ku1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                break;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                h77 h77Var = chatActivityEnterView.P0;
                if (h77Var != null) {
                    h77Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                pm.i3(new xu1(chatActivityEnterView, (byte) 2), 120L);
                break;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new vw1(chatActivityEnterView), chatActivityEnterView.N4);
                break;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.M1(true, 2147483646, 0, 0L, true);
                h77 h77Var2 = chatActivityEnterView2.P0;
                if (h77Var2 != null) {
                    h77Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                h77 h77Var3 = chatActivityEnterView.P0;
                if (h77Var3 != null) {
                    h77Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                pm.i3(new xu1(chatActivityEnterView, (byte) 6), 600L);
                break;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                h77 h77Var4 = chatActivityEnterView.P0;
                if (h77Var4 != null) {
                    h77Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                qd.e(chatActivityEnterView.U, chatActivityEnterView.m(), null);
                chatActivityEnterView.y2();
                pm.i3(new xu1(chatActivityEnterView, (byte) 3), 320L);
                break;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                ku1 ku1Var3 = chatActivityEnterView.H3;
                prc prcVar = chatActivityEnterView.w2;
                if (prcVar != null && chatActivityEnterView.I0 != null && ku1Var3 != null) {
                    rd7.w1(chatActivityEnterView.U);
                    boolean z = i21.a;
                    ch9 ch9Var = new ch9(prcVar);
                    ch9Var.e = true;
                    ch9Var.setResourceProvider(chatActivityEnterView.N4);
                    ch9Var.N = ku1Var3;
                    ch9Var.s = ku1Var3.Y;
                    ch9Var.w = ku1Var3.e0;
                    ch9Var.P = new tv1(chatActivityEnterView, (byte) 24);
                    ch9Var.O = new tv1(chatActivityEnterView, (byte) 25);
                    ku1Var3.presentFragment(ch9Var);
                    break;
                }
                break;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                ku1 ku1Var4 = chatActivityEnterView.H3;
                if (ku1Var4 != null) {
                    ku1Var4.showDialog(new gn8((e) ku1Var4, 43, true));
                    break;
                }
                break;
            case 20:
                float f20 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 21:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.t2(true, true);
                chatActivityEnterView.c0 = null;
                break;
            case 22:
                float f22 = ChatActivityEnterView.s9;
                chatActivityEnterView.z1();
                break;
            case 23:
                float f23 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(false);
                break;
            case 24:
                float f24 = ChatActivityEnterView.s9;
                hx1 hx1Var3 = chatActivityEnterView.I0;
                if (hx1Var3 != null) {
                    hx1Var3.setText("");
                    break;
                }
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                hx1 hx1Var4 = chatActivityEnterView.I0;
                if (hx1Var4 != null) {
                    hx1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 27:
                float f26 = ChatActivityEnterView.s9;
                chatActivityEnterView.I();
                break;
            case 28:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.n();
                break;
            default:
                float f28 = ChatActivityEnterView.s9;
                chatActivityEnterView.u0();
                break;
        }
    }
}
