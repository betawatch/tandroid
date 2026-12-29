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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jp1(Object obj, byte b) {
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
        ff4 ff4Var;
        dc7 dc7Var;
        ue4 ue4Var;
        ue4 ue4Var2;
        yv1 yv1Var;
        ie ieVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xi7) obj).a(Boolean.FALSE);
                break;
            case 1:
                ((a) obj).invalidate();
                break;
            case 2:
                ((a8) obj).performClick();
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
                or1 or1Var = (or1) obj;
                i = ((e) ((yv1) or1Var.d)).currentAccount;
                ex7.f(i).j(or1Var.b);
                break;
            case 6:
                pr1 pr1Var = (pr1) obj;
                i2 = ((e) pr1Var.d).currentAccount;
                ex7.f(i2).j(pr1Var.a);
                break;
            case 7:
                ((es1) obj).J3.M4();
                break;
            case 8:
                ((hs1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                lu1 lu1Var = ((eu1) obj).c.a;
                i3 = ((e) lu1Var.U).currentAccount;
                bundle.putLong("user_id", t9f.h(i3).n);
                lu1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((nu1) obj).b.M7(true);
                break;
            case 11:
                ((nr1) obj).c(false);
                break;
            case 12:
                yv1 yv1Var2 = ((lv1) obj).h;
                yv1Var2.getNotificationCenter().j(yv1Var2.ra);
                break;
            case 13:
                yv1 yv1Var3 = ((rv1) obj).b;
                yv1Var3.o0.getSearchField().requestFocus();
                nm.J3(yv1Var3.o0.getSearchField());
                if (yv1Var3.Ya > 0) {
                    so1 so1Var = new so1(yv1Var3, b2);
                    yv1Var3.Za = so1Var;
                    nm.i3(so1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((ex1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((yy1) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((zy1) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                nm.F2((tof) obj);
                break;
            case 19:
                ((zz1) obj).p0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((n02) obj).s = null;
                break;
            case 22:
                x02 x02Var = (x02) obj;
                x02Var.L = false;
                boolean e = ve4.e(x02Var.r);
                if (e && (((ieVar = (yv1Var = x02Var.r).d4) == null || ieVar.getVisibility() != 0 || yv1Var.d4.getAlpha() < 0.5f) && ve4.d(x02Var.I))) {
                    yv1 yv1Var4 = x02Var.r;
                    if (!yv1Var4.Lb || !yv1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        ff4Var = x02Var.h;
                        if (ff4Var.b == null) {
                            x02Var.s = null;
                        }
                        dc7Var = x02Var.s;
                        if (dc7Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !x.H(dc7Var) || x.G()) {
                        }
                        ff4Var.c(e, e, z2, ve4.l(x02Var.r));
                        x02Var.e();
                        ue4Var = x02Var.J;
                        if (ue4Var != null) {
                            ue4Var.a.b(z);
                            x02Var.J.a.c();
                        }
                        if (!x02Var.x || x02Var.e.size() > 0 || x02Var.h.b != null || ((ue4Var2 = x02Var.J) != null && !ue4Var2.a.c.isEmpty())) {
                            x02Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                ff4Var = x02Var.h;
                if (ff4Var.b == null) {
                }
                dc7Var = x02Var.s;
                z2 = dc7Var != null ? false : false;
                ff4Var.c(e, e, z2, ve4.l(x02Var.r));
                x02Var.e();
                ue4Var = x02Var.J;
                if (ue4Var != null) {
                }
                if (!x02Var.x) {
                }
                x02Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((g22) obj).e0.H2.f();
                break;
            case 24:
                p32 p32Var = (p32) obj;
                p32Var.U = p32Var.r;
                break;
            case 25:
                c52 c52Var = (c52) ((gl) obj).b;
                try {
                    File file = c52Var.g0;
                    if (file == null) {
                        c52Var.h0();
                    } else {
                        c52Var.g0(file);
                    }
                    c52Var.o0();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u62) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((s62) obj).c;
                c72 c72Var = chatAttachAlertPhotoLayout2.h0;
                if (c72Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    c72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                p72 p72Var = (p72) obj;
                w22 w22Var = p72Var.d;
                if (p72Var.i0) {
                    k22 k22Var = w22Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = w22Var.s1;
                    if (k22Var == p72Var && chatAttachAlertPhotoLayout3 != null) {
                        a8 a8Var = chatAttachAlertPhotoLayout3.A1;
                        a8Var.setIcon(R.drawable.ic_ab_back);
                        a8Var.setText(fj6.M0(2131753710, null));
                        a8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                p82 p82Var = (p82) obj;
                p82Var.B1 = -1;
                p82Var.z1 = null;
                break;
        }
    }
}
