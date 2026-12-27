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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tq1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0129  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        xi4 xi4Var;
        vh7 vh7Var;
        mi4 mi4Var;
        mi4 mi4Var2;
        rx1 rx1Var;
        me meVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vo7) obj).a(Boolean.FALSE);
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
                ((o) obj).a(Boolean.FALSE, null);
                break;
            case 5:
                ys1 ys1Var = (ys1) obj;
                i = ((e) ((rx1) ys1Var.d)).currentAccount;
                e38.f(i).j(ys1Var.b);
                break;
            case 6:
                zs1 zs1Var = (zs1) obj;
                i2 = ((e) zs1Var.d).currentAccount;
                e38.f(i2).j(zs1Var.a);
                break;
            case 7:
                ((pt1) obj).J3.M4();
                break;
            case 8:
                ((st1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                zv1 zv1Var = ((sv1) obj).c.a;
                i3 = ((e) zv1Var.U).currentAccount;
                bundle.putLong("user_id", mfe.h(i3).n);
                zv1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((bw1) obj).b.M7(true);
                break;
            case 11:
                ((xs1) obj).c(false);
                break;
            case 12:
                rx1 rx1Var2 = ((cx1) obj).h;
                rx1Var2.getNotificationCenter().j(rx1Var2.ra);
                break;
            case 13:
                rx1 rx1Var3 = ((ix1) obj).b;
                rx1Var3.o0.getSearchField().requestFocus();
                an.J3(rx1Var3.o0.getSearchField());
                if (rx1Var3.Ya > 0) {
                    bq1 bq1Var = new bq1(rx1Var3, b2);
                    rx1Var3.Za = bq1Var;
                    an.i3(bq1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((yy1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((s02) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((t02) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                an.F2((mue) obj);
                break;
            case 19:
                ((t12) obj).C0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((h22) obj).s = null;
                break;
            case 22:
                r22 r22Var = (r22) obj;
                r22Var.L = false;
                boolean e = ni4.e(r22Var.r);
                if (e && (((meVar = (rx1Var = r22Var.r).d4) == null || meVar.getVisibility() != 0 || rx1Var.d4.getAlpha() < 0.5f) && ni4.d(r22Var.I))) {
                    rx1 rx1Var4 = r22Var.r;
                    if (!rx1Var4.Lb || !rx1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        xi4Var = r22Var.h;
                        if (xi4Var.b == null) {
                            r22Var.s = null;
                        }
                        vh7Var = r22Var.s;
                        if (vh7Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !x.H(vh7Var) || x.G()) {
                        }
                        xi4Var.c(e, e, z2, ni4.l(r22Var.r));
                        r22Var.e();
                        mi4Var = r22Var.J;
                        if (mi4Var != null) {
                            mi4Var.a.b(z);
                            r22Var.J.a.c();
                        }
                        if (!r22Var.x || r22Var.e.size() > 0 || r22Var.h.b != null || ((mi4Var2 = r22Var.J) != null && !mi4Var2.a.c.isEmpty())) {
                            r22Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                xi4Var = r22Var.h;
                if (xi4Var.b == null) {
                }
                vh7Var = r22Var.s;
                z2 = vh7Var != null ? false : false;
                xi4Var.c(e, e, z2, ni4.l(r22Var.r));
                r22Var.e();
                mi4Var = r22Var.J;
                if (mi4Var != null) {
                }
                if (!r22Var.x) {
                }
                r22Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((c42) obj).e0.H2.f();
                break;
            case 24:
                m52 m52Var = (m52) obj;
                m52Var.U = m52Var.r;
                break;
            case 25:
                z62 z62Var = (z62) ((tl) obj).b;
                try {
                    File file = z62Var.g0;
                    if (file == null) {
                        z62Var.h0();
                    } else {
                        z62Var.g0(file);
                    }
                    z62Var.o0();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t82) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((r82) obj).c;
                b92 b92Var = chatAttachAlertPhotoLayout2.h0;
                if (b92Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    b92Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                o92 o92Var = (o92) obj;
                t42 t42Var = o92Var.d;
                if (o92Var.i0) {
                    h42 h42Var = t42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = t42Var.s1;
                    if (h42Var == o92Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(qo6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                oa2 oa2Var = (oa2) obj;
                oa2Var.B1 = -1;
                oa2Var.z1 = null;
                break;
        }
    }
}
