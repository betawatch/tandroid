// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.n;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ko1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        jb4 jb4Var;
        n57 n57Var;
        hm6 hm6Var;
        hm6 hm6Var2;
        ku1 ku1Var;
        ke keVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ec7) obj).a(Boolean.FALSE);
                break;
            case 1:
                ((a) obj).invalidate();
                break;
            case 2:
                ((c8) obj).performClick();
                break;
            case 3:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 4:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 5:
                oq1 oq1Var = (oq1) obj;
                i = ((e) ((ku1) oq1Var.d)).currentAccount;
                jq7.f(i).j(oq1Var.b);
                break;
            case 6:
                pq1 pq1Var = (pq1) obj;
                i2 = ((e) pq1Var.d).currentAccount;
                jq7.f(i2).j(pq1Var.a);
                break;
            case 7:
                ((cr1) obj).J3.M4();
                break;
            case 8:
                ((fr1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                et1 et1Var = ((xs1) obj).c.a;
                i3 = ((e) et1Var.U).currentAccount;
                bundle.putLong("user_id", yhf.h(i3).n);
                et1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((ku1) ((pe) obj).c).M7(true);
                break;
            case 11:
                ((nq1) obj).c(false);
                break;
            case 12:
                ku1 ku1Var2 = ((xt1) obj).h;
                ku1Var2.getNotificationCenter().j(ku1Var2.ra);
                break;
            case 13:
                ku1 ku1Var3 = ((du1) obj).b;
                ku1Var3.o0.getSearchField().requestFocus();
                pm.J3(ku1Var3.o0.getSearchField());
                if (ku1Var3.Ya > 0) {
                    sn1 sn1Var = new sn1(ku1Var3, b2);
                    ku1Var3.Za = sn1Var;
                    pm.i3(sn1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((qv1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((kx1) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((lx1) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.m2();
                break;
            case 18:
                pm.F2((uwf) obj);
                break;
            case 19:
                ((iy1) obj).F0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((wy1) obj).s = null;
                break;
            case 22:
                gz1 gz1Var = (gz1) obj;
                gz1Var.L = false;
                boolean e = ab4.e(gz1Var.r);
                if (e && (((keVar = (ku1Var = gz1Var.r).d4) == null || keVar.getVisibility() != 0 || ku1Var.d4.getAlpha() < 0.5f) && ab4.d(gz1Var.I))) {
                    ku1 ku1Var4 = gz1Var.r;
                    if (!ku1Var4.Lb || !ku1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        jb4Var = gz1Var.h;
                        if (jb4Var.b == null) {
                            gz1Var.s = null;
                        }
                        n57Var = gz1Var.s;
                        if (n57Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !x.H(n57Var) || x.G()) {
                        }
                        jb4Var.c(e, e, z2, ab4.l(gz1Var.r));
                        gz1Var.e();
                        hm6Var = gz1Var.J;
                        if (hm6Var != null) {
                            ((hb4) hm6Var.c).b(z);
                            ((hb4) gz1Var.J.c).c();
                        }
                        if (!gz1Var.x || gz1Var.e.size() > 0 || gz1Var.h.b != null || ((hm6Var2 = gz1Var.J) != null && !((hb4) hm6Var2.c).c.isEmpty())) {
                            gz1Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                jb4Var = gz1Var.h;
                if (jb4Var.b == null) {
                }
                n57Var = gz1Var.s;
                z2 = n57Var != null ? false : false;
                jb4Var.c(e, e, z2, ab4.l(gz1Var.r));
                gz1Var.e();
                hm6Var = gz1Var.J;
                if (hm6Var != null) {
                }
                if (!gz1Var.x) {
                }
                gz1Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((p02) obj).e0.H2.f();
                break;
            case 24:
                y12 y12Var = (y12) obj;
                y12Var.U = y12Var.r;
                break;
            case 25:
                l32 l32Var = (l32) ((il) obj).b;
                try {
                    File file = l32Var.g0;
                    if (file == null) {
                        l32Var.h0();
                    } else {
                        l32Var.g0(file);
                    }
                    l32Var.o0();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d52) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((b52) obj).c;
                k52 k52Var = chatAttachAlertPhotoLayout2.h0;
                if (k52Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    k52Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                x52 x52Var = (x52) obj;
                f12 f12Var = x52Var.d;
                if (x52Var.i0) {
                    t02 t02Var = f12Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = f12Var.s1;
                    if (t02Var == x52Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(md6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                s62 s62Var = (s62) obj;
                s62Var.B1 = -1;
                s62Var.z1 = null;
                break;
        }
    }
}
