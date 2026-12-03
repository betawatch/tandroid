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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ss0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ts0) obj).a();
                break;
            case 1:
                xt0 xt0Var = (xt0) obj;
                if (xt0Var.isAttachedToWindow() && !xt0Var.c.canScrollVertically(1)) {
                    xt0Var.a();
                    break;
                }
                break;
            case 2:
                ((zv3) obj).requestFocus();
                break;
            case 3:
                k11.u(((gw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                ((tx0) obj).invalidate();
                break;
            case 5:
                ((bo) obj).e();
                break;
            case 6:
                ky0 ky0Var = (ky0) ((pn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = ky0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ky0Var);
                }
                try {
                    ky0Var.E();
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((dy0) obj).b.E();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 8:
                bz0 bz0Var = (bz0) obj;
                if (bz0Var.d() != null) {
                    bz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 9:
                ((ez0) obj).f();
                break;
            case 10:
                e11 e11Var = (e11) obj;
                e11Var.d.C();
                e11Var.a.quitSafely();
                break;
            case 11:
                t31 t31Var = ((k21) obj).b;
                x21 x21Var = t31Var.e;
                x21Var.transitionRunningEnter = false;
                x21Var.onEnterTransitionEnd();
                if (t31Var.v) {
                    t31Var.i(true);
                    break;
                }
                break;
            case 12:
                ol.g(((TL_account.TL_businessChatLink) obj).link);
                b41.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 13:
                b71 b71Var = (b71) obj;
                b71Var.d.clear();
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                b71Var.Z();
                b71Var.finishFragment();
                break;
            case 14:
                ba2 ba2Var = (ba2) obj;
                ArrayList d1 = ol.d1();
                File file = (File) d1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(mka.d0)) {
                    int size = d1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) d1.get(i);
                        if (file2.getAbsolutePath().startsWith(mka.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    ol.d3(new wq0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ba2Var));
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            case 15:
                ((o71) obj).dismiss();
                break;
            case 16:
                ((ia1) ((r8) obj).b).l0(true);
                break;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 18:
                lb1 lb1Var = (lb1) ((p1) obj).b;
                try {
                    CameraView cameraView = lb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, lb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = lb1Var.d;
                if (cameraView2 != null) {
                    lb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 19:
                cc1 cc1Var = (cc1) obj;
                if (gc6.e(512)) {
                    cc1Var.invalidateSelf();
                    break;
                }
                break;
            case 20:
                ((kc1) obj).c.a0 = false;
                break;
            case 21:
                ((oc1) obj).invalidateSelf();
                break;
            case 22:
                Runnable runnable = ((fd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                gd1 gd1Var = (gd1) obj;
                gd1Var.h = null;
                gd1Var.g = null;
                ((Runnable) gd1Var.f).run();
                break;
            case 24:
                jf1 jf1Var = (jf1) obj;
                if1 if1Var = jf1Var.a;
                if (if1Var != null) {
                    if1Var.requestFocus();
                    ol.F3(jf1Var.a);
                    break;
                }
                break;
            case 25:
                wf1 wf1Var = (wf1) obj;
                String str = wf1Var.r;
                if (str == null || str.length() > 0) {
                    wf1Var.n = true;
                    wf1Var.d0(wf1Var.w.size() <= 0);
                    wf1Var.n = false;
                    break;
                }
                break;
            case 26:
                og1 og1Var = (og1) obj;
                if (og1Var.W != -1) {
                    og1Var.Y.getNotificationCenter().j(og1Var.W);
                    og1Var.W = -1;
                }
                if (d21.a) {
                    ve4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 27:
                xg1 xg1Var = ((wg1) obj).f;
                xg1Var.getNotificationCenter().j(xg1Var.L0);
                break;
            case 28:
                t00 t00Var = (t00) obj;
                Runnable runnable2 = (Runnable) t00Var.w;
                t00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                ((st) obj).a(Boolean.FALSE);
                break;
        }
    }
}
