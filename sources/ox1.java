// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ox1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        oc ocVar;
        yz1 yz1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.r1();
                break;
            case 1:
                float f2 = ChatActivityEnterView.j9;
                gz1 gz1Var = chatActivityEnterView.N0;
                if (gz1Var != null) {
                    gz1Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.x1());
                    break;
                }
                break;
            case 2:
                float f3 = ChatActivityEnterView.j9;
                if (!chatActivityEnterView.Q2 && chatActivityEnterView.E()) {
                    chatActivityEnterView.o1();
                    break;
                }
                break;
            case 3:
                float f4 = ChatActivityEnterView.j9;
                chatActivityEnterView.g2(false);
                break;
            case 4:
                float f5 = ChatActivityEnterView.j9;
                cm.w1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                zw1 zw1Var = chatActivityEnterView.H3;
                tkd b2 = tkd.b(i, j, j, str, str2, 2, 0, zw1Var != null ? zw1Var.p7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.L1.O().l(b2) != null) {
                    dr0 dr0Var = chatActivityEnterView.p0;
                    if (dr0Var != null) {
                        dr0Var.setOpened(false);
                        break;
                    }
                } else if (!bi6.r(chatActivityEnterView.n0)) {
                    TLRPC.User X1 = ep7.s1(chatActivityEnterView.U).X1(Long.valueOf(chatActivityEnterView.I3));
                    String E1 = ep7.s1(chatActivityEnterView.U).E1(X1 != null ? X1.restriction_reason : null);
                    if (!TextUtils.isEmpty(E1)) {
                        ep7.s1(chatActivityEnterView.U);
                        ep7.g5(E1, zw1Var);
                        break;
                    } else {
                        ty0 ty0Var = new ty0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        ty0Var.B(false);
                        ty0Var.F0 = true;
                        ty0Var.p0 = chatActivityEnterView.G3;
                        ty0Var.x(zw1Var, b2);
                        ty0Var.show();
                        dr0 dr0Var2 = chatActivityEnterView.p0;
                        if (dr0Var2 != null) {
                            dr0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    k21 k21Var = new k21();
                    k21Var.c = new ox1(chatActivityEnterView, (byte) 16);
                    l21.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, k21Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.p0 != null && !alf.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.j9;
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var != null) {
                    ui7Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.j9;
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    c12Var.G0();
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.j9;
                chatActivityEnterView.B0(true);
                break;
            case 9:
                float f10 = ChatActivityEnterView.j9;
                iz1 iz1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.Y6 = 0;
                        cm.r(iz1Var);
                        cm.g3(iz1Var, 150L);
                        break;
                    }
                }
                break;
            case 10:
                float f11 = ChatActivityEnterView.j9;
                chatActivityEnterView.P(true);
                break;
            case 11:
                float f12 = ChatActivityEnterView.j9;
                chatActivityEnterView.n3();
                break;
            case 12:
                float f13 = ChatActivityEnterView.j9;
                chatActivityEnterView.J1();
                break;
            case 13:
                float f14 = ChatActivityEnterView.j9;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.j9;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 15:
                float f16 = ChatActivityEnterView.j9;
                zw1 zw1Var2 = chatActivityEnterView.H3;
                if (zw1Var2 != null) {
                    zw1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 16:
                float f17 = ChatActivityEnterView.j9;
                cm.f3(new ox1(chatActivityEnterView, (byte) 23));
                break;
            case 17:
                float f18 = ChatActivityEnterView.j9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 18:
                float f19 = ChatActivityEnterView.j9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 19:
                float f20 = ChatActivityEnterView.j9;
                yz1 yz1Var2 = chatActivityEnterView.I0;
                if (yz1Var2 != null) {
                    yz1Var2.setText("");
                    break;
                }
                break;
            case 20:
                float f21 = ChatActivityEnterView.j9;
                yz1 yz1Var3 = chatActivityEnterView.I0;
                if (yz1Var3 != null) {
                    yz1Var3.setText("");
                }
                chatActivityEnterView.P(true);
                break;
            case 21:
                float f22 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.D6 && (ocVar = chatActivityEnterView.A6) != null) {
                    ocVar.e(false);
                    break;
                }
                break;
            case 22:
                chatActivityEnterView.G1();
                break;
            case 23:
                float f23 = ChatActivityEnterView.j9;
                dr0 dr0Var3 = chatActivityEnterView.p0;
                if (dr0Var3 != null) {
                    dr0Var3.setOpened(false);
                    break;
                }
                break;
            case 24:
                float f24 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.J1 == et3.J) {
                    et3 et3Var = chatActivityEnterView.B6;
                    long j2 = et3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + et3Var.a : 0L;
                    break;
                }
                break;
            case 25:
                float f25 = ChatActivityEnterView.j9;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 26:
                float f26 = ChatActivityEnterView.j9;
                if (!chatActivityEnterView.Q2) {
                    chatActivityEnterView.P(true);
                    break;
                }
                break;
            case 27:
                float f27 = ChatActivityEnterView.j9;
                chatActivityEnterView.K2 = null;
                if (cm.R1()) {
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
                if (!chatActivityEnterView.b3 && z && (yz1Var = chatActivityEnterView.I0) != null) {
                    try {
                        yz1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            case 28:
                float f28 = ChatActivityEnterView.j9;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null) {
                    if (chatActivityEnterView.U8 == null) {
                        s02Var.getLayoutParams().height = chatActivityEnterView.v4;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                    break;
                }
                break;
            default:
                float f29 = ChatActivityEnterView.j9;
                zw1 zw1Var3 = chatActivityEnterView.H3;
                if (zw1Var3 != null && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.D2(zw1Var3.e, zw1Var3.w8);
                    break;
                }
                break;
        }
    }
}
