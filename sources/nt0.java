// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ((nx3) obj).requestFocus();
                break;
            case 5:
                e21.u(((yw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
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
                    tg4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((wy0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
                x11 x11Var = (x11) obj;
                x11Var.d.C();
                x11Var.a.quitSafely();
                break;
            case 13:
                n41 n41Var = ((f31) obj).b;
                s31 s31Var = n41Var.e;
                s31Var.transitionRunningEnter = false;
                s31Var.onEnterTransitionEnd();
                if (n41Var.v) {
                    n41Var.i(true);
                    break;
                }
                break;
            case 14:
                nm.g(((wrb) obj).link);
                u41.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                v71 v71Var = (v71) obj;
                v71Var.d.clear();
                v71Var.getMessagesController().n4.h(v71Var.e, v71Var.d);
                v71Var.h0();
                v71Var.finishFragment();
                break;
            case 16:
                fa2 fa2Var = (fa2) obj;
                ArrayList g1 = nm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(fna.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(fna.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    nm.h3(new vr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), fa2Var));
                    break;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((i81) obj).dismiss();
                break;
            case 18:
                ((za1) ((s8) obj).b).t0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                bc1 bc1Var = (bc1) ((o1) obj).b;
                try {
                    CameraView cameraView = bc1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, bc1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = bc1Var.d;
                if (cameraView2 != null) {
                    bc1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                sc1 sc1Var = (sc1) obj;
                if (crh.e(512)) {
                    sc1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((ed1) ((rj) obj).d).d0 = false;
                break;
            case 23:
                ((dd1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((vd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                wd1 wd1Var = (wd1) obj;
                wd1Var.h = null;
                wd1Var.g = null;
                ((Runnable) wd1Var.f).run();
                break;
            case 26:
                mg1 mg1Var = (mg1) obj;
                String str = mg1Var.r;
                if (str == null || str.length() > 0) {
                    mg1Var.n = true;
                    mg1Var.l0(mg1Var.w.size() <= 0);
                    mg1Var.n = false;
                    break;
                }
                break;
            case 27:
                ch1 ch1Var = (ch1) obj;
                if (ch1Var.W != -1) {
                    ch1Var.Y.getNotificationCenter().j(ch1Var.W);
                    ch1Var.W = -1;
                }
                if (y21.a) {
                    tg4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                jh1 jh1Var = ((ih1) obj).f;
                jh1Var.getNotificationCenter().j(jh1Var.O0);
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
