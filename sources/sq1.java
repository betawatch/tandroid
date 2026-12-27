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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq1(Object obj, byte b) {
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
        wi4 wi4Var;
        hh7 hh7Var;
        li4 li4Var;
        li4 li4Var2;
        qx1 qx1Var;
        me meVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ho7) obj).a(Boolean.FALSE);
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
                xs1 xs1Var = (xs1) obj;
                i = ((e) ((qx1) xs1Var.d)).currentAccount;
                q28.f(i).j(xs1Var.b);
                break;
            case 6:
                ys1 ys1Var = (ys1) obj;
                i2 = ((e) ys1Var.d).currentAccount;
                q28.f(i2).j(ys1Var.a);
                break;
            case 7:
                ((ot1) obj).J3.M4();
                break;
            case 8:
                ((rt1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                yv1 yv1Var = ((rv1) obj).c.a;
                i3 = ((e) yv1Var.U).currentAccount;
                bundle.putLong("user_id", aee.h(i3).n);
                yv1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((aw1) obj).b.M7(true);
                break;
            case 11:
                ((ws1) obj).c(false);
                break;
            case 12:
                qx1 qx1Var2 = ((bx1) obj).h;
                qx1Var2.getNotificationCenter().j(qx1Var2.ra);
                break;
            case 13:
                qx1 qx1Var3 = ((hx1) obj).b;
                qx1Var3.o0.getSearchField().requestFocus();
                an.J3(qx1Var3.o0.getSearchField());
                if (qx1Var3.Ya > 0) {
                    aq1 aq1Var = new aq1(qx1Var3, b2);
                    qx1Var3.Za = aq1Var;
                    an.i3(aq1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((xy1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((r02) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((s02) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                an.F2((yse) obj);
                break;
            case 19:
                ((s12) obj).B0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((g22) obj).s = null;
                break;
            case 22:
                q22 q22Var = (q22) obj;
                q22Var.L = false;
                boolean e = mi4.e(q22Var.r);
                if (e && (((meVar = (qx1Var = q22Var.r).d4) == null || meVar.getVisibility() != 0 || qx1Var.d4.getAlpha() < 0.5f) && mi4.d(q22Var.I))) {
                    qx1 qx1Var4 = q22Var.r;
                    if (!qx1Var4.Lb || !qx1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        wi4Var = q22Var.h;
                        if (wi4Var.b == null) {
                            q22Var.s = null;
                        }
                        hh7Var = q22Var.s;
                        if (hh7Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !x.H(hh7Var) || x.G()) {
                        }
                        wi4Var.c(e, e, z2, mi4.l(q22Var.r));
                        q22Var.e();
                        li4Var = q22Var.J;
                        if (li4Var != null) {
                            li4Var.a.b(z);
                            q22Var.J.a.c();
                        }
                        if (!q22Var.x || q22Var.e.size() > 0 || q22Var.h.b != null || ((li4Var2 = q22Var.J) != null && !li4Var2.a.c.isEmpty())) {
                            q22Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                wi4Var = q22Var.h;
                if (wi4Var.b == null) {
                }
                hh7Var = q22Var.s;
                z2 = hh7Var != null ? false : false;
                wi4Var.c(e, e, z2, mi4.l(q22Var.r));
                q22Var.e();
                li4Var = q22Var.J;
                if (li4Var != null) {
                }
                if (!q22Var.x) {
                }
                q22Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((b42) obj).e0.H2.f();
                break;
            case 24:
                l52 l52Var = (l52) obj;
                l52Var.U = l52Var.r;
                break;
            case 25:
                y62 y62Var = (y62) ((tl) obj).b;
                try {
                    File file = y62Var.g0;
                    if (file == null) {
                        y62Var.h0();
                    } else {
                        y62Var.g0(file);
                    }
                    y62Var.o0();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s82) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((q82) obj).c;
                a92 a92Var = chatAttachAlertPhotoLayout2.h0;
                if (a92Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    a92Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                n92 n92Var = (n92) obj;
                s42 s42Var = n92Var.d;
                if (n92Var.i0) {
                    g42 g42Var = s42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = s42Var.s1;
                    if (g42Var == n92Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(oo6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                na2 na2Var = (na2) obj;
                na2Var.B1 = -1;
                na2Var.z1 = null;
                break;
        }
    }
}
