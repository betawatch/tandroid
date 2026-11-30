// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ io1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        pb4 pb4Var;
        a77 a77Var;
        fb4 fb4Var;
        fb4 fb4Var2;
        cv1 cv1Var;
        zc zcVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 1:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 2:
                gq1 gq1Var = (gq1) obj;
                i = ((e) ((cv1) gq1Var.d)).currentAccount;
                lq7.f(i).j(gq1Var.b);
                break;
            case 3:
                hq1 hq1Var = (hq1) obj;
                i2 = ((e) ((cv1) hq1Var.e)).currentAccount;
                lq7.f(i2).j(hq1Var.c);
                break;
            case 4:
                ((yq1) obj).G3.F4();
                break;
            case 5:
                ((br1) obj).T.D0.J(false);
                break;
            case 6:
                Bundle bundle = new Bundle();
                lt1 lt1Var = ((ft1) obj).c.a;
                i3 = ((e) lt1Var.R).currentAccount;
                bundle.putLong("user_id", wec.h(i3).n);
                lt1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 7:
                ((nt1) obj).b.C7(true);
                break;
            case 8:
                ((fq1) obj).c(false);
                break;
            case 9:
                cv1 cv1Var2 = ((nu1) obj).h;
                cv1Var2.getNotificationCenter().j(cv1Var2.ha);
                break;
            case 10:
                cv1 cv1Var3 = ((tu1) obj).b;
                cv1Var3.k0.getSearchField().requestFocus();
                hl.F3(cv1Var3.k0.getSearchField());
                if (cv1Var3.Oa > 0) {
                    jm1 jm1Var = new jm1(cv1Var3, (byte) 27);
                    cv1Var3.Pa = jm1Var;
                    hl.e3(jm1Var, 200L);
                    break;
                }
                break;
            case 11:
                int i4 = ChatActivityEnterView.X7;
                ((ew1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 12:
                ((Dialog) obj).dismiss();
                break;
            case 13:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((zx1) obj).c;
                int i5 = ChatActivityEnterView.X7;
                chatActivityEnterView.e2(true);
                break;
            case 14:
                ChatActivityEnterView chatActivityEnterView2 = ((ay1) obj).f;
                int i6 = ChatActivityEnterView.X7;
                chatActivityEnterView2.f2();
                break;
            case 15:
                hl.C2((xrc) obj);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    ef7.e1().edit().putInt("voicepausehint", 3).apply();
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
            case 17:
                ((lz1) obj).s = null;
                break;
            case 18:
                vz1 vz1Var = (vz1) obj;
                vz1Var.I = false;
                boolean e = gb4.e(vz1Var.r);
                if (e && (((zcVar = (cv1Var = vz1Var.r).Z3) == null || zcVar.getVisibility() != 0 || cv1Var.Z3.getAlpha() < 0.5f) && gb4.d(vz1Var.F))) {
                    cv1 cv1Var4 = vz1Var.r;
                    if (!cv1Var4.wb || !cv1Var4.xb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        pb4Var = vz1Var.h;
                        if (pb4Var.b == null) {
                            vz1Var.s = null;
                        }
                        a77Var = vz1Var.s;
                        if (a77Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(a77Var) || z3.G())) {
                            z2 = true;
                        }
                        pb4Var.c(e, e, z2, gb4.l(vz1Var.r));
                        vz1Var.e();
                        fb4Var = vz1Var.G;
                        if (fb4Var != null) {
                            fb4Var.a.b(z);
                            vz1Var.G.a.c();
                        }
                        if (!vz1Var.x || vz1Var.e.size() > 0 || vz1Var.h.b != null || ((fb4Var2 = vz1Var.G) != null && !fb4Var2.a.c.isEmpty())) {
                            vz1Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                pb4Var = vz1Var.h;
                if (pb4Var.b == null) {
                }
                a77Var = vz1Var.s;
                if (a77Var != null) {
                    pb4Var.c(e, e, z2, gb4.l(vz1Var.r));
                    vz1Var.e();
                    fb4Var = vz1Var.G;
                    if (fb4Var != null) {
                    }
                    if (!vz1Var.x) {
                    }
                    vz1Var.h(z ? 100L : 400L);
                } else {
                    pb4Var.c(e, e, z2, gb4.l(vz1Var.r));
                    vz1Var.e();
                    fb4Var = vz1Var.G;
                    if (fb4Var != null) {
                    }
                    if (!vz1Var.x) {
                    }
                    vz1Var.h(z ? 100L : 400L);
                }
                break;
            case 19:
                ((f12) obj).r0.x3.f();
                break;
            case 20:
                n22 n22Var = (n22) obj;
                n22Var.R = n22Var.r;
                break;
            case 21:
                z32 z32Var = (z32) ((ak) obj).b;
                try {
                    File file = z32Var.P;
                    if (file == null) {
                        z32Var.S();
                    } else {
                        z32Var.R(file);
                    }
                    z32Var.a0();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 22:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((q52) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout2.t0(-1, true);
                break;
            case 23:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = ((o52) obj).c;
                x52 x52Var = chatAttachAlertPhotoLayout3.Q;
                if (x52Var != null && !chatAttachAlertPhotoLayout3.b.J) {
                    x52Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 24:
                j62 j62Var = (j62) obj;
                s12 s12Var = j62Var.b;
                if (j62Var.R && (chatAttachAlertPhotoLayout = s12Var.d2) != null) {
                    chatAttachAlertPhotoLayout.h1.setIcon(R.drawable.ic_ab_back);
                    chatAttachAlertPhotoLayout.h1.setText(xd6.M0(2131753741, null));
                    chatAttachAlertPhotoLayout.h1.setRightIcon(0);
                    break;
                }
                break;
            case 25:
                h72 h72Var = (h72) obj;
                h72Var.m1 = -1;
                h72Var.l1 = null;
                break;
            case 26:
                n92 n92Var = ((k92) obj).a;
                n92Var.e.setImageDrawable(n92Var.r);
                n92Var.c0.o(R.drawable.msg_addphoto, xd6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = n92Var.D0;
                if (user != null) {
                    user.photo = null;
                    n92Var.getMessagesController().i4(n92Var.D0, true, false);
                }
                n92Var.P0 = true;
                if (n92Var.S0 == null) {
                    n92Var.S0 = new p59(R.raw.camera_outline, hl.M(50.0f), hl.M(50.0f), false, null);
                }
                n92Var.c0.e.setTranslationX(-hl.M(8.0f));
                n92Var.c0.e.setAnimation(n92Var.S0);
                break;
            case 27:
                zb2 zb2Var = ((nc2) obj).e;
                if (zb2Var != null) {
                    zb2Var.i();
                    break;
                }
                break;
            case 28:
                ((wc2) obj).m();
                break;
            default:
                ((pd2) obj).setVisibility(8);
                break;
        }
    }
}
