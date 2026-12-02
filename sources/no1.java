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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ no1(Object obj, byte b) {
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
        kc4 kc4Var;
        z77 z77Var;
        ac4 ac4Var;
        ac4 ac4Var2;
        ov1 ov1Var;
        yc ycVar;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) obj).invalidate();
                break;
            case 1:
                ((a8) obj).performClick();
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
                sq1 sq1Var = (sq1) obj;
                i = ((e) ((ov1) sq1Var.d)).currentAccount;
                or7.f(i).j(sq1Var.b);
                break;
            case 5:
                tq1 tq1Var = (tq1) obj;
                i2 = ((e) ((ov1) tq1Var.e)).currentAccount;
                or7.f(i2).j(tq1Var.c);
                break;
            case 6:
                ((jr1) obj).G3.G4();
                break;
            case 7:
                ((mr1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                xt1 xt1Var = ((rt1) obj).c.a;
                i3 = ((e) xt1Var.R).currentAccount;
                bundle.putLong("user_id", dgc.h(i3).n);
                xt1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((zt1) obj).b.D7(true);
                break;
            case 10:
                ((rq1) obj).c(false);
                break;
            case 11:
                ov1 ov1Var2 = ((zu1) obj).h;
                ov1Var2.getNotificationCenter().j(ov1Var2.ha);
                break;
            case 12:
                ov1 ov1Var3 = ((fv1) obj).b;
                ov1Var3.k0.getSearchField().requestFocus();
                gl.F3(ov1Var3.k0.getSearchField());
                if (ov1Var3.Oa > 0) {
                    vm1 vm1Var = new vm1(ov1Var3, (byte) 27);
                    ov1Var3.Pa = vm1Var;
                    gl.e3(vm1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.X7;
                ((qw1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((ly1) obj).c;
                int i5 = ChatActivityEnterView.X7;
                chatActivityEnterView.f2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((my1) obj).f;
                int i6 = ChatActivityEnterView.X7;
                chatActivityEnterView2.g2();
                break;
            case 17:
                gl.C2((ctc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    fg7.e1().edit().putInt("voicepausehint", 3).apply();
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
                ((wz1) obj).s = null;
                break;
            case 20:
                g02 g02Var = (g02) obj;
                g02Var.I = false;
                boolean e = bc4.e(g02Var.r);
                if (e && (((ycVar = (ov1Var = g02Var.r).Z3) == null || ycVar.getVisibility() != 0 || ov1Var.Z3.getAlpha() < 0.5f) && bc4.d(g02Var.F))) {
                    ov1 ov1Var4 = g02Var.r;
                    if (!ov1Var4.wb || !ov1Var4.xb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        kc4Var = g02Var.h;
                        if (kc4Var.b == null) {
                            g02Var.s = null;
                        }
                        z77Var = g02Var.s;
                        if (z77Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(z77Var) || z3.G())) {
                            z2 = true;
                        }
                        kc4Var.c(e, e, z2, bc4.l(g02Var.r));
                        g02Var.e();
                        ac4Var = g02Var.G;
                        if (ac4Var != null) {
                            ac4Var.a.b(z);
                            g02Var.G.a.c();
                        }
                        if (!g02Var.x || g02Var.e.size() > 0 || g02Var.h.b != null || ((ac4Var2 = g02Var.G) != null && !ac4Var2.a.c.isEmpty())) {
                            g02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                kc4Var = g02Var.h;
                if (kc4Var.b == null) {
                }
                z77Var = g02Var.s;
                if (z77Var != null) {
                    kc4Var.c(e, e, z2, bc4.l(g02Var.r));
                    g02Var.e();
                    ac4Var = g02Var.G;
                    if (ac4Var != null) {
                    }
                    if (!g02Var.x) {
                    }
                    g02Var.h(z ? 100L : 400L);
                } else {
                    kc4Var.c(e, e, z2, bc4.l(g02Var.r));
                    g02Var.e();
                    ac4Var = g02Var.G;
                    if (ac4Var != null) {
                    }
                    if (!g02Var.x) {
                    }
                    g02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((s12) obj).q0.E2.f();
                break;
            case 22:
                d32 d32Var = (d32) obj;
                d32Var.R = d32Var.r;
                break;
            case 23:
                p42 p42Var = (p42) ((zj) obj).b;
                try {
                    File file = p42Var.d0;
                    if (file == null) {
                        p42Var.g0();
                    } else {
                        p42Var.f0(file);
                    }
                    p42Var.n0();
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((i62) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((g62) obj).c;
                p62 p62Var = chatAttachAlertPhotoLayout2.e0;
                if (p62Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    p62Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                c72 c72Var = (c72) obj;
                j22 j22Var = c72Var.d;
                if (c72Var.f0) {
                    x12 x12Var = j22Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = j22Var.p1;
                    if (x12Var == c72Var && chatAttachAlertPhotoLayout3 != null) {
                        a8 a8Var = chatAttachAlertPhotoLayout3.r1;
                        a8Var.setIcon(R.drawable.ic_ab_back);
                        a8Var.setText(ue6.M0(2131753741, null));
                        a8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                b82 b82Var = (b82) obj;
                b82Var.y1 = -1;
                b82Var.w1 = null;
                break;
            case 28:
                ha2 ha2Var = ((ea2) obj).a;
                ha2Var.e.setImageDrawable(ha2Var.r);
                ha2Var.c0.o(R.drawable.msg_addphoto, ue6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ha2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ha2Var.getMessagesController().i4(ha2Var.D0, true, false);
                }
                ha2Var.P0 = true;
                if (ha2Var.S0 == null) {
                    ha2Var.S0 = new t69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                ha2Var.c0.e.setTranslationX(-gl.M(8.0f));
                ha2Var.c0.e.setAnimation(ha2Var.S0);
                break;
            default:
                sc2 sc2Var = ((gd2) obj).e;
                if (sc2Var != null) {
                    sc2Var.h();
                    break;
                }
                break;
        }
    }
}
