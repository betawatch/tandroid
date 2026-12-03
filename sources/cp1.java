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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp1(Object obj, byte b) {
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
        gd4 gd4Var;
        u87 u87Var;
        vc4 vc4Var;
        vc4 vc4Var2;
        cw1 cw1Var;
        hd hdVar;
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
                gr1 gr1Var = (gr1) obj;
                i = ((e) ((cw1) gr1Var.d)).currentAccount;
                es7.f(i).j(gr1Var.b);
                break;
            case 5:
                hr1 hr1Var = (hr1) obj;
                i2 = ((e) ((cw1) hr1Var.e)).currentAccount;
                es7.f(i2).j(hr1Var.c);
                break;
            case 6:
                ((xr1) obj).G3.G4();
                break;
            case 7:
                ((as1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                lu1 lu1Var = ((fu1) obj).c.a;
                i3 = ((e) lu1Var.R).currentAccount;
                bundle.putLong("user_id", ygc.h(i3).n);
                lu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((nu1) obj).b.D7(true);
                break;
            case 10:
                ((fr1) obj).c(false);
                break;
            case 11:
                cw1 cw1Var2 = ((nv1) obj).h;
                cw1Var2.getNotificationCenter().j(cw1Var2.ha);
                break;
            case 12:
                cw1 cw1Var3 = ((tv1) obj).b;
                cw1Var3.k0.getSearchField().requestFocus();
                pl.G3(cw1Var3.k0.getSearchField());
                if (cw1Var3.Oa > 0) {
                    jn1 jn1Var = new jn1(cw1Var3, (byte) 27);
                    cw1Var3.Pa = jn1Var;
                    pl.f3(jn1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.Y7;
                ((ex1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((zy1) obj).c;
                int i5 = ChatActivityEnterView.Y7;
                chatActivityEnterView.d2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((az1) obj).f;
                int i6 = ChatActivityEnterView.Y7;
                chatActivityEnterView2.e2();
                break;
            case 17:
                pl.D2((xtc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    ah7.e1().edit().putInt("voicepausehint", 3).apply();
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
                ((k02) obj).s = null;
                break;
            case 20:
                u02 u02Var = (u02) obj;
                u02Var.I = false;
                boolean e = wc4.e(u02Var.r);
                if (e && (((hdVar = (cw1Var = u02Var.r).Z3) == null || hdVar.getVisibility() != 0 || cw1Var.Z3.getAlpha() < 0.5f) && wc4.d(u02Var.F))) {
                    cw1 cw1Var4 = u02Var.r;
                    if (!cw1Var4.wb || !cw1Var4.xb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        gd4Var = u02Var.h;
                        if (gd4Var.b == null) {
                            u02Var.s = null;
                        }
                        u87Var = u02Var.s;
                        if (u87Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(u87Var) || z3.G())) {
                            z2 = true;
                        }
                        gd4Var.c(e, e, z2, wc4.l(u02Var.r));
                        u02Var.e();
                        vc4Var = u02Var.G;
                        if (vc4Var != null) {
                            vc4Var.a.b(z);
                            u02Var.G.a.c();
                        }
                        if (!u02Var.x || u02Var.e.size() > 0 || u02Var.h.b != null || ((vc4Var2 = u02Var.G) != null && !vc4Var2.a.c.isEmpty())) {
                            u02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                gd4Var = u02Var.h;
                if (gd4Var.b == null) {
                }
                u87Var = u02Var.s;
                if (u87Var != null) {
                    gd4Var.c(e, e, z2, wc4.l(u02Var.r));
                    u02Var.e();
                    vc4Var = u02Var.G;
                    if (vc4Var != null) {
                    }
                    if (!u02Var.x) {
                    }
                    u02Var.h(z ? 100L : 400L);
                } else {
                    gd4Var.c(e, e, z2, wc4.l(u02Var.r));
                    u02Var.e();
                    vc4Var = u02Var.G;
                    if (vc4Var != null) {
                    }
                    if (!u02Var.x) {
                    }
                    u02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((g22) obj).u0.E2.f();
                break;
            case 22:
                r32 r32Var = (r32) obj;
                r32Var.R = r32Var.r;
                break;
            case 23:
                d52 d52Var = (d52) ((ik) obj).b;
                try {
                    File file = d52Var.d0;
                    if (file == null) {
                        d52Var.g0();
                    } else {
                        d52Var.f0(file);
                    }
                    d52Var.n0();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w62) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((u62) obj).c;
                d72 d72Var = chatAttachAlertPhotoLayout2.e0;
                if (d72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    d72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                q72 q72Var = (q72) obj;
                x22 x22Var = q72Var.d;
                if (q72Var.f0) {
                    l22 l22Var = x22Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = x22Var.p1;
                    if (l22Var == q72Var && chatAttachAlertPhotoLayout3 != null) {
                        a8 a8Var = chatAttachAlertPhotoLayout3.r1;
                        a8Var.setIcon(R.drawable.ic_ab_back);
                        a8Var.setText(qf6.M0(2131753741, null));
                        a8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                p82 p82Var = (p82) obj;
                p82Var.y1 = -1;
                p82Var.w1 = null;
                break;
            case 28:
                va2 va2Var = ((sa2) obj).a;
                va2Var.e.setImageDrawable(va2Var.r);
                va2Var.c0.o(R.drawable.msg_addphoto, qf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = va2Var.D0;
                if (user != null) {
                    user.photo = null;
                    va2Var.getMessagesController().j4(va2Var.D0, true, false);
                }
                va2Var.P0 = true;
                if (va2Var.S0 == null) {
                    va2Var.S0 = new l79(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
                }
                va2Var.c0.e.setTranslationX(-pl.M(8.0f));
                va2Var.c0.e.setAnimation(va2Var.S0);
                break;
            default:
                gd2 gd2Var = ((ud2) obj).e;
                if (gd2Var != null) {
                    gd2Var.h();
                    break;
                }
                break;
        }
    }
}
