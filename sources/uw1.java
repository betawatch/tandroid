// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ uw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
        az1 az1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.U7;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.E()) {
                    chatActivityEnterView.l1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.U7;
                chatActivityEnterView.d2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.U7;
                bm.w1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                gw1 gw1Var = chatActivityEnterView.E3;
                z9d b2 = z9d.b(i5, j, j, str, str2, 2, 0, gw1Var != null ? gw1Var.i7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().l(b2) != null) {
                    nq0 nq0Var = chatActivityEnterView.m0;
                    if (nq0Var != null) {
                        nq0Var.setOpened(false);
                        break;
                    }
                } else if (!sc6.r(chatActivityEnterView.k0)) {
                    TLRPC.User X1 = ij7.s1(chatActivityEnterView.R).X1(Long.valueOf(chatActivityEnterView.F3));
                    String E1 = ij7.s1(chatActivityEnterView.R).E1(X1 != null ? X1.restriction_reason : null);
                    if (!TextUtils.isEmpty(E1)) {
                        ij7.s1(chatActivityEnterView.R);
                        ij7.g5(E1, gw1Var);
                        break;
                    } else {
                        fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        fy0Var.B(false);
                        fy0Var.C0 = true;
                        fy0Var.m0 = chatActivityEnterView.D3;
                        fy0Var.x(gw1Var, b2);
                        fy0Var.show();
                        nq0 nq0Var2 = chatActivityEnterView.m0;
                        if (nq0Var2 != null) {
                            nq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    u11 u11Var = new u11();
                    u11Var.c = new uw1(chatActivityEnterView, (byte) 15);
                    v11.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, u11Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.m0 != null && !u9f.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.U7;
                jy1 jy1Var = chatActivityEnterView.K0;
                if (jy1Var != null) {
                    jy1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.u1());
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.U7;
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.L0();
                    break;
                }
                break;
            case 7:
                int i9 = ChatActivityEnterView.U7;
                yc7 yc7Var = chatActivityEnterView.M0;
                if (yc7Var != null) {
                    yc7Var.f(chatActivityEnterView.n6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 8:
                int i10 = ChatActivityEnterView.U7;
                chatActivityEnterView.z0(true);
                break;
            case 9:
                int i11 = ChatActivityEnterView.U7;
                chatActivityEnterView.N2();
                break;
            case 10:
                int i12 = ChatActivityEnterView.U7;
                chatActivityEnterView.G1();
                break;
            case 11:
                int i13 = ChatActivityEnterView.U7;
                ly1 ly1Var = chatActivityEnterView.X6;
                if (chatActivityEnterView.T6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.T6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.V6 = 0;
                        bm.r(ly1Var);
                        bm.g3(ly1Var, 150L);
                        break;
                    }
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.U7;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.U7;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 14:
                int i16 = ChatActivityEnterView.U7;
                gw1 gw1Var2 = chatActivityEnterView.E3;
                if (gw1Var2 != null) {
                    gw1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.U7;
                bm.f3(new uw1(chatActivityEnterView, (byte) 22));
                break;
            case 16:
                int i18 = ChatActivityEnterView.U7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.U7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 18:
                int i20 = ChatActivityEnterView.U7;
                az1 az1Var2 = chatActivityEnterView.F0;
                if (az1Var2 != null) {
                    az1Var2.setText("");
                    break;
                }
                break;
            case 19:
                int i21 = ChatActivityEnterView.U7;
                az1 az1Var3 = chatActivityEnterView.F0;
                if (az1Var3 != null) {
                    az1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 20:
                int i22 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.A6 && (ocVar = chatActivityEnterView.x6) != null) {
                    ocVar.e(false);
                    break;
                }
                break;
            case 21:
                chatActivityEnterView.D1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.U7;
                nq0 nq0Var3 = chatActivityEnterView.m0;
                if (nq0Var3 != null) {
                    nq0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.G1 == nq3.J) {
                    nq3 nq3Var = chatActivityEnterView.y6;
                    long j2 = nq3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + nq3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.U7;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.U7;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.U7;
                chatActivityEnterView.H2 = null;
                if (bm.R1()) {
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
                if (!chatActivityEnterView.Y2 && z && (az1Var = chatActivityEnterView.F0) != null) {
                    try {
                        az1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.U7;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
                        tz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.U7;
                gw1 gw1Var3 = chatActivityEnterView.E3;
                if (gw1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.A2(gw1Var3.e, gw1Var3.t8);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.U7;
                chatActivityEnterView.I2();
                break;
        }
    }
}
