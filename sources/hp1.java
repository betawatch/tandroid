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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        td4 td4Var;
        k97 k97Var;
        jd4 jd4Var;
        jd4 jd4Var2;
        gw1 gw1Var;
        ld ldVar;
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
                lr1 lr1Var = (lr1) obj;
                i = ((e) ((gw1) lr1Var.d)).currentAccount;
                yt7.f(i).j(lr1Var.b);
                break;
            case 5:
                mr1 mr1Var = (mr1) obj;
                i2 = ((e) ((gw1) mr1Var.e)).currentAccount;
                yt7.f(i2).j(mr1Var.c);
                break;
            case 6:
                ((cs1) obj).H3.G4();
                break;
            case 7:
                ((fs1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                pu1 pu1Var = ((ju1) obj).c.a;
                i3 = ((e) pu1Var.R).currentAccount;
                bundle.putLong("user_id", uic.h(i3).n);
                pu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((ru1) obj).b.D7(true);
                break;
            case 10:
                ((kr1) obj).c(false);
                break;
            case 11:
                gw1 gw1Var2 = ((rv1) obj).h;
                gw1Var2.getNotificationCenter().j(gw1Var2.ha);
                break;
            case 12:
                gw1 gw1Var3 = ((xv1) obj).b;
                gw1Var3.k0.getSearchField().requestFocus();
                ul.G3(gw1Var3.k0.getSearchField());
                if (gw1Var3.Oa > 0) {
                    nn1 nn1Var = new nn1(gw1Var3, (byte) 29);
                    gw1Var3.Pa = nn1Var;
                    ul.f3(nn1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.W7;
                ((ix1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((dz1) obj).c;
                int i5 = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((ez1) obj).f;
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView2.e2();
                break;
            case 17:
                ul.D2((tvc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    qh7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.z().H0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.C0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((o02) obj).s = null;
                break;
            case 20:
                y02 y02Var = (y02) obj;
                y02Var.I = false;
                boolean e = kd4.e(y02Var.r);
                if (e && (((ldVar = (gw1Var = y02Var.r).Z3) == null || ldVar.getVisibility() != 0 || gw1Var.Z3.getAlpha() < 0.5f) && kd4.d(y02Var.F))) {
                    gw1 gw1Var4 = y02Var.r;
                    if (!gw1Var4.Bb || !gw1Var4.Cb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        td4Var = y02Var.h;
                        if (td4Var.b == null) {
                            y02Var.s = null;
                        }
                        k97Var = y02Var.s;
                        if (k97Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(k97Var) || z3.G())) {
                            z2 = true;
                        }
                        td4Var.c(e, e, z2, kd4.l(y02Var.r));
                        y02Var.e();
                        jd4Var = y02Var.G;
                        if (jd4Var != null) {
                            jd4Var.a.b(z);
                            y02Var.G.a.c();
                        }
                        if (!y02Var.x || y02Var.e.size() > 0 || y02Var.h.b != null || ((jd4Var2 = y02Var.G) != null && !jd4Var2.a.c.isEmpty())) {
                            y02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                td4Var = y02Var.h;
                if (td4Var.b == null) {
                }
                k97Var = y02Var.s;
                if (k97Var != null) {
                    td4Var.c(e, e, z2, kd4.l(y02Var.r));
                    y02Var.e();
                    jd4Var = y02Var.G;
                    if (jd4Var != null) {
                    }
                    if (!y02Var.x) {
                    }
                    y02Var.h(z ? 100L : 400L);
                } else {
                    td4Var.c(e, e, z2, kd4.l(y02Var.r));
                    y02Var.e();
                    jd4Var = y02Var.G;
                    if (jd4Var != null) {
                    }
                    if (!y02Var.x) {
                    }
                    y02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((k22) obj).a0.E2.f();
                break;
            case 22:
                v32 v32Var = (v32) obj;
                v32Var.R = v32Var.r;
                break;
            case 23:
                h52 h52Var = (h52) ((ok) obj).b;
                try {
                    File file = h52Var.d0;
                    if (file == null) {
                        h52Var.g0();
                    } else {
                        h52Var.f0(file);
                    }
                    h52Var.n0();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a72) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((y62) obj).c;
                h72 h72Var = chatAttachAlertPhotoLayout2.e0;
                if (h72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    h72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                u72 u72Var = (u72) obj;
                b32 b32Var = u72Var.d;
                if (u72Var.f0) {
                    p22 p22Var = b32Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = b32Var.p1;
                    if (p22Var == u72Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.r1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(fg6.M0(2131753741, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                t82 t82Var = (t82) obj;
                t82Var.y1 = -1;
                t82Var.w1 = null;
                break;
            case 28:
                za2 za2Var = ((wa2) obj).a;
                za2Var.e.setImageDrawable(za2Var.r);
                za2Var.c0.o(R.drawable.msg_addphoto, fg6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = za2Var.D0;
                if (user != null) {
                    user.photo = null;
                    za2Var.getMessagesController().j4(za2Var.D0, true, false);
                }
                za2Var.P0 = true;
                if (za2Var.S0 == null) {
                    za2Var.S0 = new d99(R.raw.camera_outline, ul.M(50.0f), ul.M(50.0f), false, null);
                }
                za2Var.c0.e.setTranslationX(-ul.M(8.0f));
                za2Var.c0.e.setAnimation(za2Var.S0);
                break;
            default:
                kd2 kd2Var = ((yd2) obj).e;
                if (kd2Var != null) {
                    kd2Var.g();
                    break;
                }
                break;
        }
    }
}
