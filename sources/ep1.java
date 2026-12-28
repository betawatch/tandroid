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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ep1(Object obj, byte b) {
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
        ef4 ef4Var;
        xa7 xa7Var;
        te4 te4Var;
        te4 te4Var2;
        yv1 yv1Var;
        ie ieVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sh7) obj).a(Boolean.FALSE);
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
                mr1 mr1Var = (mr1) obj;
                i = ((e) ((yv1) mr1Var.d)).currentAccount;
                yv7.f(i).j(mr1Var.b);
                break;
            case 6:
                nr1 nr1Var = (nr1) obj;
                i2 = ((e) nr1Var.d).currentAccount;
                yv7.f(i2).j(nr1Var.a);
                break;
            case 7:
                ((cs1) obj).J3.M4();
                break;
            case 8:
                ((fs1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                ku1 ku1Var = ((du1) obj).c.a;
                i3 = ((e) ku1Var.U).currentAccount;
                bundle.putLong("user_id", b6f.h(i3).n);
                ku1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((mu1) obj).b.M7(true);
                break;
            case 11:
                ((lr1) obj).c(false);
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
                    qo1 qo1Var = new qo1(yv1Var3, b2);
                    yv1Var3.Za = qo1Var;
                    nm.i3(qo1Var, 200L);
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
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((xy1) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((yy1) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                nm.F2((zkf) obj);
                break;
            case 19:
                ((yz1) obj).q0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((m02) obj).s = null;
                break;
            case 22:
                w02 w02Var = (w02) obj;
                w02Var.L = false;
                boolean e = ue4.e(w02Var.r);
                if (e && (((ieVar = (yv1Var = w02Var.r).d4) == null || ieVar.getVisibility() != 0 || yv1Var.d4.getAlpha() < 0.5f) && ue4.d(w02Var.I))) {
                    yv1 yv1Var4 = w02Var.r;
                    if (!yv1Var4.Lb || !yv1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        ef4Var = w02Var.h;
                        if (ef4Var.b == null) {
                            w02Var.s = null;
                        }
                        xa7Var = w02Var.s;
                        if (xa7Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !x.H(xa7Var) || x.G()) {
                        }
                        ef4Var.c(e, e, z2, ue4.l(w02Var.r));
                        w02Var.e();
                        te4Var = w02Var.J;
                        if (te4Var != null) {
                            te4Var.a.b(z);
                            w02Var.J.a.c();
                        }
                        if (!w02Var.x || w02Var.e.size() > 0 || w02Var.h.b != null || ((te4Var2 = w02Var.J) != null && !te4Var2.a.c.isEmpty())) {
                            w02Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                ef4Var = w02Var.h;
                if (ef4Var.b == null) {
                }
                xa7Var = w02Var.s;
                z2 = xa7Var != null ? false : false;
                ef4Var.c(e, e, z2, ue4.l(w02Var.r));
                w02Var.e();
                te4Var = w02Var.J;
                if (te4Var != null) {
                }
                if (!w02Var.x) {
                }
                w02Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((f22) obj).e0.H2.f();
                break;
            case 24:
                o32 o32Var = (o32) obj;
                o32Var.U = o32Var.r;
                break;
            case 25:
                b52 b52Var = (b52) ((gl) obj).b;
                try {
                    File file = b52Var.g0;
                    if (file == null) {
                        b52Var.h0();
                    } else {
                        b52Var.g0(file);
                    }
                    b52Var.o0();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t62) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((r62) obj).c;
                b72 b72Var = chatAttachAlertPhotoLayout2.h0;
                if (b72Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    b72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                o72 o72Var = (o72) obj;
                v22 v22Var = o72Var.d;
                if (o72Var.i0) {
                    j22 j22Var = v22Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = v22Var.s1;
                    if (j22Var == o72Var && chatAttachAlertPhotoLayout3 != null) {
                        a8 a8Var = chatAttachAlertPhotoLayout3.A1;
                        a8Var.setIcon(R.drawable.ic_ab_back);
                        a8Var.setText(ki6.M0(2131753710, null));
                        a8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                o82 o82Var = (o82) obj;
                o82Var.B1 = -1;
                o82Var.z1 = null;
                break;
        }
    }
}
