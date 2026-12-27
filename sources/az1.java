// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ az1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                i12 i12Var = chatActivityEnterView.Y0;
                if (i12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        i12Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    break;
                }
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                qx1 qx1Var = chatActivityEnterView.H3;
                if (qx1Var != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.J2(qx1Var.e, qx1Var.z8);
                    break;
                }
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.R2();
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                s12 s12Var = chatActivityEnterView.R3;
                if (s12Var != null) {
                    s12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 4:
            case 26:
                chatActivityEnterView.x2();
                break;
            case 5:
                float f5 = ChatActivityEnterView.s9;
                an.F2(chatActivityEnterView.R);
                break;
            case 6:
                float f6 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.b3 && !chatActivityEnterView.Q2 && chatActivityEnterView.T3 != null) {
                    chatActivityEnterView.G0().v();
                    break;
                }
                break;
            case 7:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.v1();
                break;
            case 8:
                float f8 = ChatActivityEnterView.s9;
                w51.b0(chatActivityEnterView.H3).T(oo6.M0(2131752654, null)).j();
                break;
            case 9:
                float f9 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.s7 != 0 && !chatActivityEnterView.B1()) {
                    chatActivityEnterView.R(true);
                    break;
                }
                break;
            case 10:
                float f10 = ChatActivityEnterView.s9;
                o02 o02Var = chatActivityEnterView.I0;
                if (o02Var != null) {
                    o02Var.setText("");
                    break;
                }
                break;
            case 11:
                float f11 = ChatActivityEnterView.s9;
                o02 o02Var2 = chatActivityEnterView.I0;
                if (o02Var2 != null) {
                    o02Var2.setText("");
                }
                chatActivityEnterView.R(true);
                break;
            case 12:
                float f12 = ChatActivityEnterView.s9;
                qx1 qx1Var2 = chatActivityEnterView.H3;
                if (qx1Var2 == null || qx1Var2.isLastFragment()) {
                    chatActivityEnterView.W();
                }
                chatActivityEnterView.i7 = null;
                break;
            case 13:
                float f13 = ChatActivityEnterView.s9;
                hj7 hj7Var = chatActivityEnterView.P0;
                if (hj7Var != null) {
                    hj7Var.f(false);
                    chatActivityEnterView.P0 = null;
                }
                an.i3(new ey1(chatActivityEnterView, (byte) 2), 120L);
                break;
            case 14:
                float f14 = ChatActivityEnterView.s9;
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new b02(chatActivityEnterView), chatActivityEnterView.N4);
                break;
            case 15:
                float f15 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.L1(true, 2147483646, 0, 0L, true);
                hj7 hj7Var2 = chatActivityEnterView2.P0;
                if (hj7Var2 != null) {
                    hj7Var2.f(false);
                    chatActivityEnterView2.P0 = null;
                    break;
                }
                break;
            case 16:
                float f16 = ChatActivityEnterView.s9;
                hj7 hj7Var3 = chatActivityEnterView.P0;
                if (hj7Var3 != null) {
                    hj7Var3.f(false);
                    chatActivityEnterView.P0 = null;
                }
                an.i3(new ey1(chatActivityEnterView, (byte) 6), 600L);
                break;
            case 17:
                float f17 = ChatActivityEnterView.s9;
                hj7 hj7Var4 = chatActivityEnterView.P0;
                if (hj7Var4 != null) {
                    hj7Var4.f(false);
                    chatActivityEnterView.P0 = null;
                }
                sd.e(chatActivityEnterView.U, chatActivityEnterView.n(), null);
                chatActivityEnterView.x2();
                an.i3(new ey1(chatActivityEnterView, (byte) 3), 320L);
                break;
            case 18:
                float f18 = ChatActivityEnterView.s9;
                qx1 qx1Var3 = chatActivityEnterView.H3;
                j6c j6cVar = chatActivityEnterView.w2;
                if (j6cVar != null && chatActivityEnterView.I0 != null && qx1Var3 != null) {
                    wp7.w1(chatActivityEnterView.U);
                    boolean z = z31.a;
                    fx9 fx9Var = new fx9(j6cVar);
                    fx9Var.e = true;
                    fx9Var.setResourceProvider(chatActivityEnterView.N4);
                    fx9Var.N = qx1Var3;
                    fx9Var.s = qx1Var3.Y;
                    fx9Var.w = qx1Var3.e0;
                    fx9Var.P = new az1(chatActivityEnterView, (byte) 24);
                    fx9Var.O = new az1(chatActivityEnterView, (byte) 25);
                    qx1Var3.presentFragment(fx9Var);
                    break;
                }
                break;
            case 19:
                float f19 = ChatActivityEnterView.s9;
                qx1 qx1Var4 = chatActivityEnterView.H3;
                if (qx1Var4 != null) {
                    qx1Var4.showDialog(new w09((e) qx1Var4, 43, true));
                    break;
                }
                break;
            case 20:
                float f20 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3) {
                    chatActivityEnterView.R(true);
                    break;
                }
                break;
            case 21:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.s2(true, true);
                chatActivityEnterView.c0 = null;
                break;
            case 22:
                float f22 = ChatActivityEnterView.s9;
                chatActivityEnterView.y1();
                break;
            case 23:
                float f23 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(false);
                break;
            case 24:
                float f24 = ChatActivityEnterView.s9;
                o02 o02Var3 = chatActivityEnterView.I0;
                if (o02Var3 != null) {
                    o02Var3.setText("");
                    break;
                }
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                o02 o02Var4 = chatActivityEnterView.I0;
                if (o02Var4 != null) {
                    o02Var4.setText("");
                }
                chatActivityEnterView.R(true);
                break;
            case 27:
                float f26 = ChatActivityEnterView.s9;
                chatActivityEnterView.I();
                break;
            case 28:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.o();
                break;
            default:
                float f28 = ChatActivityEnterView.s9;
                chatActivityEnterView.u0();
                break;
        }
    }
}
