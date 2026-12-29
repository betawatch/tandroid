// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mt0) obj).c();
                break;
            case 1:
                ((ot0) obj).a();
                break;
            case 2:
                ((pt0) obj).a();
                break;
            case 3:
                qu0 qu0Var = (qu0) obj;
                if (qu0Var.isAttachedToWindow() && !qu0Var.c.canScrollVertically(1)) {
                    qu0Var.a();
                    break;
                }
                break;
            case 4:
                ((ox3) obj).requestFocus();
                break;
            case 5:
                f21.u(((zw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                ((my0) obj).invalidate();
                break;
            case 7:
                ((cp) obj).e();
                break;
            case 8:
                dz0 dz0Var = (dz0) ((qo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = dz0Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dz0Var);
                }
                try {
                    dz0Var.C();
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((wy0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 10:
                uz0 uz0Var = (uz0) obj;
                if (uz0Var.d() != null) {
                    uz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 11:
                ((xz0) obj).f();
                break;
            case 12:
                y11 y11Var = (y11) obj;
                y11Var.d.C();
                y11Var.a.quitSafely();
                break;
            case 13:
                o41 o41Var = ((g31) obj).b;
                t31 t31Var = o41Var.e;
                t31Var.transitionRunningEnter = false;
                t31Var.onEnterTransitionEnd();
                if (o41Var.v) {
                    o41Var.i(true);
                    break;
                }
                break;
            case 14:
                nm.g(((eub) obj).link);
                v41.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                w71 w71Var = (w71) obj;
                w71Var.d.clear();
                w71Var.getMessagesController().n4.h(w71Var.e, w71Var.d);
                w71Var.h0();
                w71Var.finishFragment();
                break;
            case 16:
                ga2 ga2Var = (ga2) obj;
                ArrayList g1 = nm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(apa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(apa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    nm.h3(new vr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ga2Var));
                    break;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((j81) obj).dismiss();
                break;
            case 18:
                ((ab1) ((s8) obj).b).t0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                cc1 cc1Var = (cc1) ((o1) obj).b;
                try {
                    CameraView cameraView = cc1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, cc1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = cc1Var.d;
                if (cameraView2 != null) {
                    cc1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                tc1 tc1Var = (tc1) obj;
                if (tuh.e(512)) {
                    tc1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((fd1) ((rj) obj).d).d0 = false;
                break;
            case 23:
                ((ed1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((wd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                xd1 xd1Var = (xd1) obj;
                xd1Var.j = null;
                xd1Var.i = null;
                ((Runnable) xd1Var.h).run();
                break;
            case 26:
                ng1 ng1Var = (ng1) obj;
                String str = ng1Var.r;
                if (str == null || str.length() > 0) {
                    ng1Var.n = true;
                    ng1Var.l0(ng1Var.w.size() <= 0);
                    ng1Var.n = false;
                    break;
                }
                break;
            case 27:
                dh1 dh1Var = (dh1) obj;
                if (dh1Var.W != -1) {
                    dh1Var.Y.getNotificationCenter().j(dh1Var.W);
                    dh1Var.W = -1;
                }
                if (z21.a) {
                    ug4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                kh1 kh1Var = ((jh1) obj).f;
                kh1Var.getNotificationCenter().j(kh1Var.O0);
                break;
            default:
                t10 t10Var = (t10) obj;
                Runnable runnable2 = (Runnable) t10Var.w;
                t10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
