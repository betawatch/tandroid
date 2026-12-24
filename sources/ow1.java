// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        oc ocVar;
        ty1 ty1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.V7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.p1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.V7;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.m1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.V7;
                chatActivityEnterView.e2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.V7;
                bm.x1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                zv1 zv1Var = chatActivityEnterView.E3;
                sdd b2 = sdd.b(i5, j, j, str, str2, 2, 0, zv1Var != null ? zv1Var.i7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.L1.P().l(b2) != null) {
                    lq0 lq0Var = chatActivityEnterView.m0;
                    if (lq0Var != null) {
                        lq0Var.setOpened(false);
                        break;
                    }
                } else if (!jd6.r(chatActivityEnterView.k0)) {
                    TLRPC.User Z1 = pk7.u1(chatActivityEnterView.R).Z1(Long.valueOf(chatActivityEnterView.F3));
                    String G1 = pk7.u1(chatActivityEnterView.R).G1(Z1 != null ? Z1.restriction_reason : null);
                    if (!TextUtils.isEmpty(G1)) {
                        pk7.u1(chatActivityEnterView.R);
                        pk7.i5(G1, zv1Var);
                        break;
                    } else {
                        by0 by0Var = new by0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        by0Var.B(false);
                        by0Var.C0 = true;
                        by0Var.m0 = chatActivityEnterView.D3;
                        by0Var.x(zv1Var, b2);
                        by0Var.show();
                        lq0 lq0Var2 = chatActivityEnterView.m0;
                        if (lq0Var2 != null) {
                            lq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    r11 r11Var = new r11();
                    r11Var.c = new ow1(chatActivityEnterView, (byte) 15);
                    s11.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, r11Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.m0 != null && !ndf.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.V7;
                cy1 cy1Var = chatActivityEnterView.K0;
                if (cy1Var != null) {
                    cy1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.v1());
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.V7;
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.I0();
                    break;
                }
                break;
            case 7:
                int i9 = ChatActivityEnterView.V7;
                fe7 fe7Var = chatActivityEnterView.M0;
                if (fe7Var != null) {
                    fe7Var.f(chatActivityEnterView.n6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 8:
                int i10 = ChatActivityEnterView.V7;
                chatActivityEnterView.A0(true);
                break;
            case 9:
                int i11 = ChatActivityEnterView.V7;
                chatActivityEnterView.P2();
                break;
            case 10:
                int i12 = ChatActivityEnterView.V7;
                chatActivityEnterView.H1();
                break;
            case 11:
                int i13 = ChatActivityEnterView.V7;
                ey1 ey1Var = chatActivityEnterView.X6;
                if (chatActivityEnterView.T6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.T6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.p0();
                        chatActivityEnterView.V6 = 0;
                        bm.r(ey1Var);
                        bm.h3(ey1Var, 150L);
                        break;
                    }
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.V7;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.V7;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 14:
                int i16 = ChatActivityEnterView.V7;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                if (zv1Var2 != null) {
                    zv1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.V7;
                bm.g3(new ow1(chatActivityEnterView, (byte) 22));
                break;
            case 16:
                int i18 = ChatActivityEnterView.V7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.V7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 18:
                int i20 = ChatActivityEnterView.V7;
                ty1 ty1Var2 = chatActivityEnterView.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setText("");
                    break;
                }
                break;
            case 19:
                int i21 = ChatActivityEnterView.V7;
                ty1 ty1Var3 = chatActivityEnterView.F0;
                if (ty1Var3 != null) {
                    ty1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 20:
                int i22 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.A6 && (ocVar = chatActivityEnterView.x6) != null) {
                    ocVar.e(false);
                    break;
                }
                break;
            case 21:
                chatActivityEnterView.E1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.V7;
                lq0 lq0Var3 = chatActivityEnterView.m0;
                if (lq0Var3 != null) {
                    lq0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.G1 == tq3.J) {
                    tq3 tq3Var = chatActivityEnterView.y6;
                    long j2 = tq3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + tq3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.V7;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.V7;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.V7;
                chatActivityEnterView.H2 = null;
                if (bm.S1()) {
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
                if (!chatActivityEnterView.Y2 && z && (ty1Var = chatActivityEnterView.F0) != null) {
                    try {
                        ty1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.V7;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.G7 == null) {
                        mz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.V7;
                zv1 zv1Var3 = chatActivityEnterView.E3;
                if (zv1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.B2(zv1Var3.e, zv1Var3.v8);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.V7;
                chatActivityEnterView.J2();
                break;
        }
    }
}
