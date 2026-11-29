// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ow1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r5.getVisibility() == 0) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ed edVar;
        ty1 ty1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.r1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.E()) {
                    chatActivityEnterView.o1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.f8;
                chatActivityEnterView.g2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.f8;
                hm.t1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                zv1 zv1Var = chatActivityEnterView.E3;
                n2d b2 = n2d.b(i5, j, j, str, str2, 2, 0, zv1Var != null ? zv1Var.k7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b2) != null) {
                    eq0 eq0Var = chatActivityEnterView.m0;
                    if (eq0Var != null) {
                        eq0Var.setOpened(false);
                        break;
                    }
                } else if (!c86.q(chatActivityEnterView.k0)) {
                    TLRPC.User Y1 = ye7.t1(chatActivityEnterView.R).Y1(Long.valueOf(chatActivityEnterView.F3));
                    String F1 = ye7.t1(chatActivityEnterView.R).F1(Y1 != null ? Y1.restriction_reason : null);
                    if (!TextUtils.isEmpty(F1)) {
                        ye7.t1(chatActivityEnterView.R);
                        ye7.g5(F1, zv1Var);
                        break;
                    } else {
                        wx0 wx0Var = new wx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        wx0Var.B(false);
                        wx0Var.C0 = true;
                        wx0Var.m0 = chatActivityEnterView.D3;
                        wx0Var.x(zv1Var, b2);
                        wx0Var.show();
                        eq0 eq0Var2 = chatActivityEnterView.m0;
                        if (eq0Var2 != null) {
                            eq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    l11 l11Var = new l11();
                    l11Var.c = new ow1(chatActivityEnterView, (byte) 13);
                    m11.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, l11Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.m0 != null && !f2f.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.f8;
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.V0();
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.f8;
                chatActivityEnterView.A0(true);
                break;
            case 7:
                int i9 = ChatActivityEnterView.f8;
                chatActivityEnterView.U2();
                break;
            case 8:
                int i10 = ChatActivityEnterView.f8;
                chatActivityEnterView.J1();
                break;
            case 9:
                int i11 = ChatActivityEnterView.f8;
                cy1 cy1Var = chatActivityEnterView.K0;
                if (cy1Var != null) {
                    cy1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.x1());
                    break;
                }
                break;
            case 10:
                int i12 = ChatActivityEnterView.f8;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                if (zv1Var2 != null) {
                    zv1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 11:
                int i13 = ChatActivityEnterView.f8;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.f8;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.f8;
                hm.c3(new ow1(chatActivityEnterView, (byte) 22));
                break;
            case 14:
                int i16 = ChatActivityEnterView.f8;
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var != null) {
                    r87Var.f(chatActivityEnterView.o6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.f8;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 16:
                int i18 = ChatActivityEnterView.f8;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.f8;
                ty1 ty1Var2 = chatActivityEnterView.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setText("");
                    break;
                }
                break;
            case 18:
                int i20 = ChatActivityEnterView.f8;
                ty1 ty1Var3 = chatActivityEnterView.F0;
                if (ty1Var3 != null) {
                    ty1Var3.setText("");
                }
                chatActivityEnterView.P(true);
                break;
            case 19:
                int i21 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.B6 && (edVar = chatActivityEnterView.y6) != null) {
                    edVar.e(false);
                    break;
                }
                break;
            case 20:
                int i22 = ChatActivityEnterView.f8;
                ey1 ey1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.Y6 = 0;
                        hm.r(ey1Var);
                        hm.d3(ey1Var, 150L);
                        break;
                    }
                }
                break;
            case 21:
                chatActivityEnterView.G1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.f8;
                eq0 eq0Var3 = chatActivityEnterView.m0;
                if (eq0Var3 != null) {
                    eq0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.G1 == zo3.J) {
                    zo3 zo3Var = chatActivityEnterView.z6;
                    long j2 = zo3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + zo3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.f8;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.f8;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.P(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.f8;
                chatActivityEnterView.k7 = false;
                if (chatActivityEnterView.F0 != null && chatActivityEnterView.S0()) {
                    hm.t1(chatActivityEnterView.F0);
                    break;
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.f8;
                chatActivityEnterView.H2 = null;
                if (hm.O1()) {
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
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.f8;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.Q7 == null) {
                        mz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.f8;
                zv1 zv1Var3 = chatActivityEnterView.E3;
                if (zv1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.G2(zv1Var3.e, zv1Var3.s8);
                    break;
                }
                break;
        }
    }
}
