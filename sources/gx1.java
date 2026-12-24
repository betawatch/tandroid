// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                int i = ChatActivityEnterView.V7;
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.m(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
            case 23:
                chatActivityEnterView.p2();
                break;
            case 2:
                int i2 = ChatActivityEnterView.V7;
                bm.F2(chatActivityEnterView.O);
                break;
            case 3:
                int i3 = ChatActivityEnterView.V7;
                if (!chatActivityEnterView.Y2 && !chatActivityEnterView.N2 && chatActivityEnterView.Q3 != null) {
                    chatActivityEnterView.E0().v();
                    break;
                }
                break;
            case 4:
                int i4 = ChatActivityEnterView.V7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.p1();
                break;
            case 5:
                int i5 = ChatActivityEnterView.V7;
                j41.b0(chatActivityEnterView.E3).T(wi6.M0(2131752686, null)).j();
                break;
            case 6:
                int i6 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.h7 != 0 && !chatActivityEnterView.v1()) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 7:
                int i7 = ChatActivityEnterView.V7;
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null) {
                    ty1Var.setText("");
                    break;
                }
                break;
            case 8:
                int i8 = ChatActivityEnterView.V7;
                ty1 ty1Var2 = chatActivityEnterView.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 9:
                int i9 = ChatActivityEnterView.V7;
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var == null || zv1Var.isLastFragment()) {
                    chatActivityEnterView.V();
                }
                chatActivityEnterView.f7 = null;
                break;
            case 10:
                int i10 = ChatActivityEnterView.V7;
                fe7 fe7Var = chatActivityEnterView.M0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.h3(new ow1(chatActivityEnterView, b2), 120L);
                break;
            case 11:
                int i11 = ChatActivityEnterView.V7;
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new gy1(chatActivityEnterView), chatActivityEnterView.K4);
                break;
            case 12:
                int i12 = ChatActivityEnterView.V7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.F1(true, 2147483646, 0, 0L, true);
                fe7 fe7Var2 = chatActivityEnterView2.M0;
                if (fe7Var2 != null) {
                    fe7Var2.f(false);
                    chatActivityEnterView2.M0 = null;
                    break;
                }
                break;
            case 13:
                int i13 = ChatActivityEnterView.V7;
                fe7 fe7Var3 = chatActivityEnterView.M0;
                if (fe7Var3 != null) {
                    fe7Var3.f(false);
                    chatActivityEnterView.M0 = null;
                }
                bm.h3(new ow1(chatActivityEnterView, (byte) 6), 600L);
                break;
            case 14:
                int i14 = ChatActivityEnterView.V7;
                fe7 fe7Var4 = chatActivityEnterView.M0;
                if (fe7Var4 != null) {
                    fe7Var4.f(false);
                    chatActivityEnterView.M0 = null;
                }
                qc.e(chatActivityEnterView.R, chatActivityEnterView.m(), null);
                chatActivityEnterView.p2();
                bm.h3(new ow1(chatActivityEnterView, (byte) 2), 320L);
                break;
            case 15:
                int i15 = ChatActivityEnterView.V7;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                TL_iv.RichMessage richMessage = chatActivityEnterView.t2;
                if (richMessage != null && chatActivityEnterView.F0 != null && zv1Var2 != null) {
                    pk7.u1(chatActivityEnterView.R);
                    boolean z = l21.a;
                    sr9 sr9Var = new sr9(richMessage);
                    sr9Var.e = true;
                    sr9Var.setResourceProvider(chatActivityEnterView.K4);
                    sr9Var.K = zv1Var2;
                    sr9Var.s = zv1Var2.V;
                    sr9Var.w = zv1Var2.b0;
                    sr9Var.M = new gx1(chatActivityEnterView, (byte) 21);
                    sr9Var.L = new gx1(chatActivityEnterView, (byte) 22);
                    zv1Var2.presentFragment(sr9Var);
                    break;
                }
                break;
            case 16:
                int i16 = ChatActivityEnterView.V7;
                zv1 zv1Var3 = chatActivityEnterView.E3;
                if (zv1Var3 != null) {
                    zv1Var3.showDialog(new lv8((e) zv1Var3, 43, true));
                    break;
                }
                break;
            case 17:
                int i17 = ChatActivityEnterView.V7;
                if (!chatActivityEnterView.N2 && !chatActivityEnterView.u3) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 18:
                int i18 = ChatActivityEnterView.V7;
                chatActivityEnterView.m2(true, true);
                chatActivityEnterView.W = null;
                break;
            case 19:
                int i19 = ChatActivityEnterView.V7;
                chatActivityEnterView.s1();
                break;
            case 20:
                int i20 = ChatActivityEnterView.V7;
                chatActivityEnterView.A0(false);
                break;
            case 21:
                int i21 = ChatActivityEnterView.V7;
                ty1 ty1Var3 = chatActivityEnterView.F0;
                if (ty1Var3 != null) {
                    ty1Var3.setText("");
                    break;
                }
                break;
            case 22:
                int i22 = ChatActivityEnterView.V7;
                ty1 ty1Var4 = chatActivityEnterView.F0;
                if (ty1Var4 != null) {
                    ty1Var4.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 24:
                int i23 = ChatActivityEnterView.V7;
                chatActivityEnterView.removeView(chatActivityEnterView.M);
                break;
            case 25:
                int i24 = ChatActivityEnterView.V7;
                chatActivityEnterView.I();
                break;
            case 26:
                int i25 = ChatActivityEnterView.V7;
                chatActivityEnterView.n();
                break;
            default:
                int i26 = ChatActivityEnterView.V7;
                chatActivityEnterView.t0();
                break;
        }
    }
}
