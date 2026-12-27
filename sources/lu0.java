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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ku0) obj).c();
                break;
            case 1:
                ((mu0) obj).a();
                break;
            case 2:
                ((nu0) obj).a();
                break;
            case 3:
                qv0 qv0Var = (qv0) obj;
                if (qv0Var.isAttachedToWindow() && !qv0Var.c.canScrollVertically(1)) {
                    qv0Var.a();
                    break;
                }
                break;
            case 4:
                ((o04) obj).requestFocus();
                break;
            case 5:
                g31.u(((yx0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                ((mz0) obj).invalidate();
                break;
            case 7:
                ((pp) obj).e();
                break;
            case 8:
                d01 d01Var = (d01) ((dp) obj).c;
                DialogInterface.OnDismissListener onDismissListener = d01Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(d01Var);
                }
                try {
                    d01Var.C();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((wz0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 10:
                u01 u01Var = (u01) obj;
                if (u01Var.d() != null) {
                    u01Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 11:
                ((x01) obj).f();
                break;
            case 12:
                z21 z21Var = (z21) obj;
                z21Var.d.C();
                z21Var.a.quitSafely();
                break;
            case 13:
                q51 q51Var = ((h41) obj).b;
                u41 u41Var = q51Var.e;
                u41Var.transitionRunningEnter = false;
                u41Var.onEnterTransitionEnd();
                if (q51Var.v) {
                    q51Var.i(true);
                    break;
                }
                break;
            case 14:
                an.g(((TL_account.TL_businessChatLink) obj).link);
                x51.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                a91 a91Var = (a91) obj;
                a91Var.d.clear();
                a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
                a91Var.h0();
                a91Var.finishFragment();
                break;
            case 16:
                hc2 hc2Var = (hc2) obj;
                ArrayList g1 = an.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(pxa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(pxa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    an.h3(new ts0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), hc2Var));
                    break;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((n91) obj).dismiss();
                break;
            case 18:
                ((gc1) ((u8) obj).b).t0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                jd1 jd1Var = (jd1) ((o1) obj).b;
                try {
                    CameraView cameraView = jd1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, jd1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = jd1Var.d;
                if (cameraView2 != null) {
                    jd1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                ae1 ae1Var = (ae1) obj;
                if (il6.e(512)) {
                    ae1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((ie1) obj).c.d0 = false;
                break;
            case 23:
                ((me1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((ef1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                ff1 ff1Var = (ff1) obj;
                ff1Var.h = null;
                ff1Var.g = null;
                ((Runnable) ff1Var.f).run();
                break;
            case 26:
                uh1 uh1Var = (uh1) obj;
                String str = uh1Var.r;
                if (str == null || str.length() > 0) {
                    uh1Var.n = true;
                    uh1Var.l0(uh1Var.w.size() <= 0);
                    uh1Var.n = false;
                    break;
                }
                break;
            case 27:
                mi1 mi1Var = (mi1) obj;
                if (mi1Var.W != -1) {
                    mi1Var.Y.getNotificationCenter().j(mi1Var.W);
                    mi1Var.W = -1;
                }
                if (a41.a) {
                    mk4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                ui1 ui1Var = ((ti1) obj).f;
                ui1Var.getNotificationCenter().j(ui1Var.O0);
                break;
            default:
                i20 i20Var = (i20) obj;
                Runnable runnable2 = (Runnable) i20Var.w;
                i20Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
