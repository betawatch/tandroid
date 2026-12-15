// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hp1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0194  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ne4 ne4Var;
        bb7 bb7Var;
        de4 de4Var;
        de4 de4Var2;
        gw1 gw1Var;
        kd kdVar;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) obj).invalidate();
                break;
            case 1:
                ((c8) obj).performClick();
                break;
            case 2:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 3:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 4:
                mr1 mr1Var = (mr1) obj;
                i = ((e) ((gw1) mr1Var.d)).currentAccount;
                sv7.f(i).j(mr1Var.b);
                break;
            case 5:
                nr1 nr1Var = (nr1) obj;
                i2 = ((e) ((gw1) nr1Var.e)).currentAccount;
                sv7.f(i2).j(nr1Var.c);
                break;
            case 6:
                ((es1) obj).H3.F4();
                break;
            case 7:
                ((hs1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                pu1 pu1Var = ((ju1) obj).c.a;
                i3 = ((e) pu1Var.R).currentAccount;
                bundle.putLong("user_id", glc.h(i3).n);
                pu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((ru1) obj).b.A7(true);
                break;
            case 10:
                ((lr1) obj).c(false);
                break;
            case 11:
                gw1 gw1Var2 = ((rv1) obj).h;
                gw1Var2.getNotificationCenter().j(gw1Var2.ka);
                break;
            case 12:
                gw1 gw1Var3 = ((xv1) obj).b;
                gw1Var3.k0.getSearchField().requestFocus();
                bm.H3(gw1Var3.k0.getSearchField());
                if (gw1Var3.Ra > 0) {
                    on1 on1Var = new on1(gw1Var3, (byte) 29);
                    gw1Var3.Sa = on1Var;
                    bm.g3(on1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.U7;
                ((jx1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((dz1) obj).c;
                int i5 = ChatActivityEnterView.U7;
                chatActivityEnterView.d2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((ez1) obj).f;
                int i6 = ChatActivityEnterView.U7;
                chatActivityEnterView2.e2();
                break;
            case 17:
                bm.E2((iyc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.y().J()) {
                    mj7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.y().B0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.m0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((p02) obj).s = null;
                break;
            case 20:
                z02 z02Var = (z02) obj;
                z02Var.I = false;
                boolean e = ee4.e(z02Var.r);
                if (e && (((kdVar = (gw1Var = z02Var.r).Z3) == null || kdVar.getVisibility() != 0 || gw1Var.Z3.getAlpha() < 0.5f) && ee4.d(z02Var.F))) {
                    gw1 gw1Var4 = z02Var.r;
                    if (!gw1Var4.Eb || !gw1Var4.Fb) {
                        z = true;
                        MediaController y = MediaController.y();
                        ne4Var = z02Var.h;
                        if (ne4Var.b == null) {
                            z02Var.s = null;
                        }
                        bb7Var = z02Var.s;
                        if (bb7Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!y.H(bb7Var) || y.G())) {
                            z2 = true;
                        }
                        ne4Var.c(e, e, z2, ee4.l(z02Var.r));
                        z02Var.e();
                        de4Var = z02Var.G;
                        if (de4Var != null) {
                            de4Var.a.b(z);
                            z02Var.G.a.c();
                        }
                        if (!z02Var.x || z02Var.e.size() > 0 || z02Var.h.b != null || ((de4Var2 = z02Var.G) != null && !de4Var2.a.c.isEmpty())) {
                            z02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController y2 = MediaController.y();
                ne4Var = z02Var.h;
                if (ne4Var.b == null) {
                }
                bb7Var = z02Var.s;
                if (bb7Var != null) {
                    ne4Var.c(e, e, z2, ee4.l(z02Var.r));
                    z02Var.e();
                    de4Var = z02Var.G;
                    if (de4Var != null) {
                    }
                    if (!z02Var.x) {
                    }
                    z02Var.h(z ? 100L : 400L);
                } else {
                    ne4Var.c(e, e, z2, ee4.l(z02Var.r));
                    z02Var.e();
                    de4Var = z02Var.G;
                    if (de4Var != null) {
                    }
                    if (!z02Var.x) {
                    }
                    z02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((k22) obj).b0.E2.f();
                break;
            case 22:
                v32 v32Var = (v32) obj;
                v32Var.R = v32Var.r;
                break;
            case 23:
                h52 h52Var = (h52) ((uk) obj).b;
                try {
                    File file = h52Var.d0;
                    if (file == null) {
                        h52Var.h0();
                    } else {
                        h52Var.g0(file);
                    }
                    h52Var.o0();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a72) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.P0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((y62) obj).c;
                i72 i72Var = chatAttachAlertPhotoLayout2.e0;
                if (i72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    i72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                v72 v72Var = (v72) obj;
                b32 b32Var = v72Var.d;
                if (v72Var.f0) {
                    p22 p22Var = b32Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = b32Var.p1;
                    if (p22Var == v72Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.D1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(ii6.M0(2131753742, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                v82 v82Var = (v82) obj;
                v82Var.y1 = -1;
                v82Var.w1 = null;
                break;
            case 28:
                fb2 fb2Var = ((bb2) obj).a;
                fb2Var.e.setImageDrawable(fb2Var.r);
                fb2Var.c0.o(R.drawable.msg_addphoto, ii6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = fb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    fb2Var.getMessagesController().j4(fb2Var.D0, true, false);
                }
                fb2Var.P0 = true;
                if (fb2Var.S0 == null) {
                    fb2Var.S0 = new eb9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                fb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                fb2Var.c0.e.setAnimation(fb2Var.S0);
                break;
            default:
                sd2 sd2Var = ((ge2) obj).e;
                if (sd2Var != null) {
                    sd2Var.q();
                    break;
                }
                break;
        }
    }
}
