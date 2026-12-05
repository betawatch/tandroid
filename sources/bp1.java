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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bp1(Object obj, byte b) {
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
        pd4 pd4Var;
        e97 e97Var;
        fd4 fd4Var;
        fd4 fd4Var2;
        bw1 bw1Var;
        hd hdVar;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) obj).invalidate();
                break;
            case 1:
                ((b8) obj).performClick();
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
                fr1 fr1Var = (fr1) obj;
                i = ((e) ((bw1) fr1Var.d)).currentAccount;
                rt7.f(i).j(fr1Var.b);
                break;
            case 5:
                gr1 gr1Var = (gr1) obj;
                i2 = ((e) ((bw1) gr1Var.e)).currentAccount;
                rt7.f(i2).j(gr1Var.c);
                break;
            case 6:
                ((wr1) obj).G3.G4();
                break;
            case 7:
                ((zr1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                ku1 ku1Var = ((eu1) obj).c.a;
                i3 = ((e) ku1Var.R).currentAccount;
                bundle.putLong("user_id", nic.h(i3).n);
                ku1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((mu1) obj).b.D7(true);
                break;
            case 10:
                ((er1) obj).c(false);
                break;
            case 11:
                bw1 bw1Var2 = ((mv1) obj).h;
                bw1Var2.getNotificationCenter().j(bw1Var2.ha);
                break;
            case 12:
                bw1 bw1Var3 = ((sv1) obj).b;
                bw1Var3.k0.getSearchField().requestFocus();
                pl.G3(bw1Var3.k0.getSearchField());
                if (bw1Var3.Oa > 0) {
                    hn1 hn1Var = new hn1(bw1Var3, (byte) 29);
                    bw1Var3.Pa = hn1Var;
                    pl.f3(hn1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.Y7;
                ((dx1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((yy1) obj).c;
                int i5 = ChatActivityEnterView.Y7;
                chatActivityEnterView.d2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj).f;
                int i6 = ChatActivityEnterView.Y7;
                chatActivityEnterView2.e2();
                break;
            case 17:
                pl.D2((mvc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    kh7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.z().H0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.z0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((j02) obj).s = null;
                break;
            case 20:
                t02 t02Var = (t02) obj;
                t02Var.I = false;
                boolean e = gd4.e(t02Var.r);
                if (e && (((hdVar = (bw1Var = t02Var.r).Z3) == null || hdVar.getVisibility() != 0 || bw1Var.Z3.getAlpha() < 0.5f) && gd4.d(t02Var.F))) {
                    bw1 bw1Var4 = t02Var.r;
                    if (!bw1Var4.Bb || !bw1Var4.Cb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        pd4Var = t02Var.h;
                        if (pd4Var.b == null) {
                            t02Var.s = null;
                        }
                        e97Var = t02Var.s;
                        if (e97Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(e97Var) || z3.G())) {
                            z2 = true;
                        }
                        pd4Var.c(e, e, z2, gd4.l(t02Var.r));
                        t02Var.e();
                        fd4Var = t02Var.G;
                        if (fd4Var != null) {
                            fd4Var.a.b(z);
                            t02Var.G.a.c();
                        }
                        if (!t02Var.x || t02Var.e.size() > 0 || t02Var.h.b != null || ((fd4Var2 = t02Var.G) != null && !fd4Var2.a.c.isEmpty())) {
                            t02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                pd4Var = t02Var.h;
                if (pd4Var.b == null) {
                }
                e97Var = t02Var.s;
                if (e97Var != null) {
                    pd4Var.c(e, e, z2, gd4.l(t02Var.r));
                    t02Var.e();
                    fd4Var = t02Var.G;
                    if (fd4Var != null) {
                    }
                    if (!t02Var.x) {
                    }
                    t02Var.h(z ? 100L : 400L);
                } else {
                    pd4Var.c(e, e, z2, gd4.l(t02Var.r));
                    t02Var.e();
                    fd4Var = t02Var.G;
                    if (fd4Var != null) {
                    }
                    if (!t02Var.x) {
                    }
                    t02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((f22) obj).u0.E2.f();
                break;
            case 22:
                q32 q32Var = (q32) obj;
                q32Var.R = q32Var.r;
                break;
            case 23:
                c52 c52Var = (c52) ((ik) obj).b;
                try {
                    File file = c52Var.d0;
                    if (file == null) {
                        c52Var.g0();
                    } else {
                        c52Var.f0(file);
                    }
                    c52Var.n0();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v62) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((t62) obj).c;
                c72 c72Var = chatAttachAlertPhotoLayout2.e0;
                if (c72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    c72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                p72 p72Var = (p72) obj;
                w22 w22Var = p72Var.d;
                if (p72Var.f0) {
                    k22 k22Var = w22Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = w22Var.p1;
                    if (k22Var == p72Var && chatAttachAlertPhotoLayout3 != null) {
                        b8 b8Var = chatAttachAlertPhotoLayout3.r1;
                        b8Var.setIcon(R.drawable.ic_ab_back);
                        b8Var.setText(ag6.M0(2131753741, null));
                        b8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                o82 o82Var = (o82) obj;
                o82Var.y1 = -1;
                o82Var.w1 = null;
                break;
            case 28:
                ua2 ua2Var = ((ra2) obj).a;
                ua2Var.e.setImageDrawable(ua2Var.r);
                ua2Var.c0.o(R.drawable.msg_addphoto, ag6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ua2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ua2Var.getMessagesController().j4(ua2Var.D0, true, false);
                }
                ua2Var.P0 = true;
                if (ua2Var.S0 == null) {
                    ua2Var.S0 = new u89(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
                }
                ua2Var.c0.e.setTranslationX(-pl.M(8.0f));
                ua2Var.c0.e.setAnimation(ua2Var.S0);
                break;
            default:
                fd2 fd2Var = ((td2) obj).e;
                if (fd2Var != null) {
                    fd2Var.h();
                    break;
                }
                break;
        }
    }
}
