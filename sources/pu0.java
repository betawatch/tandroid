// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ou0) obj).c();
                break;
            case 1:
                ((qu0) obj).a();
                break;
            case 2:
                ((ru0) obj).a();
                break;
            case 3:
                uv0 uv0Var = (uv0) obj;
                if (uv0Var.isAttachedToWindow() && !uv0Var.c.canScrollVertically(1)) {
                    uv0Var.a();
                    break;
                }
                break;
            case 4:
                ((r04) obj).requestFocus();
                break;
            case 5:
                k31.u(((cy0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                ((qz0) obj).invalidate();
                break;
            case 7:
                ((rp) obj).e();
                break;
            case 8:
                h01 h01Var = (h01) ((fp) obj).c;
                DialogInterface.OnDismissListener onDismissListener = h01Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(h01Var);
                }
                try {
                    h01Var.D();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((a01) obj).b.D();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 10:
                z01 z01Var = (z01) obj;
                if (z01Var.d() != null) {
                    z01Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 11:
                ((c11) obj).f();
                break;
            case 12:
                d31 d31Var = (d31) obj;
                d31Var.d.C();
                d31Var.a.quitSafely();
                break;
            case 13:
                u51 u51Var = ((l41) obj).b;
                y41 y41Var = u51Var.e;
                y41Var.transitionRunningEnter = false;
                y41Var.onEnterTransitionEnd();
                if (u51Var.v) {
                    u51Var.i(true);
                    break;
                }
                break;
            case 14:
                cn.g(((TL_account.TL_businessChatLink) obj).link);
                b61.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                e91 e91Var = (e91) obj;
                e91Var.d.clear();
                e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
                e91Var.g0();
                e91Var.finishFragment();
                break;
            case 16:
                nc2 nc2Var = (nc2) obj;
                ArrayList g1 = cn.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(xwa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(xwa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    cn.g3(new xs0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), nc2Var));
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((r91) obj).dismiss();
                break;
            case 18:
                ((kc1) ((u8) obj).b).s0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                nd1 nd1Var = (nd1) ((o1) obj).b;
                try {
                    CameraView cameraView = nd1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, nd1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = nd1Var.d;
                if (cameraView2 != null) {
                    nd1Var.o0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                ee1 ee1Var = (ee1) obj;
                if (ml6.e(512)) {
                    ee1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((me1) obj).c.d0 = false;
                break;
            case 23:
                ((qe1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((if1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                jf1 jf1Var = (jf1) obj;
                jf1Var.h = null;
                jf1Var.g = null;
                ((Runnable) jf1Var.f).run();
                break;
            case 26:
                yh1 yh1Var = (yh1) obj;
                String str = yh1Var.r;
                if (str == null || str.length() > 0) {
                    yh1Var.n = true;
                    yh1Var.k0(yh1Var.w.size() <= 0);
                    yh1Var.n = false;
                    break;
                }
                break;
            case 27:
                qi1 qi1Var = (qi1) obj;
                if (qi1Var.W != -1) {
                    qi1Var.Y.getNotificationCenter().j(qi1Var.W);
                    qi1Var.W = -1;
                }
                if (e41.a) {
                    rk4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                yi1 yi1Var = ((xi1) obj).f;
                yi1Var.getNotificationCenter().j(yi1Var.O0);
                break;
            default:
                k20 k20Var = (k20) obj;
                Runnable runnable2 = (Runnable) k20Var.w;
                k20Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
