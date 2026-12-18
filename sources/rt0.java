// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((st0) obj).a();
                break;
            case 1:
                wu0 wu0Var = (wu0) obj;
                if (wu0Var.isAttachedToWindow() && !wu0Var.c.canScrollVertically(1)) {
                    wu0Var.a();
                    break;
                }
                break;
            case 2:
                ((lz3) obj).requestFocus();
                break;
            case 3:
                l21.u(((ex0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                ((sy0) obj).invalidate();
                break;
            case 5:
                ((ro) obj).e();
                break;
            case 6:
                jz0 jz0Var = (jz0) ((fo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = jz0Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(jz0Var);
                }
                try {
                    jz0Var.C();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((cz0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 8:
                a01 a01Var = (a01) obj;
                if (a01Var.d() != null) {
                    a01Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 9:
                ((d01) obj).f();
                break;
            case 10:
                f21 f21Var = (f21) obj;
                f21Var.d.C();
                f21Var.a.quitSafely();
                break;
            case 11:
                w41 w41Var = ((n31) obj).b;
                a41 a41Var = w41Var.e;
                a41Var.transitionRunningEnter = false;
                a41Var.onEnterTransitionEnd();
                if (w41Var.v) {
                    w41Var.i(true);
                    break;
                }
                break;
            case 12:
                cm.g(((TL_account.TL_businessChatLink) obj).link);
                d51.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 13:
                g81 g81Var = (g81) obj;
                g81Var.d.clear();
                g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
                g81Var.g0();
                g81Var.finishFragment();
                break;
            case 14:
                ob2 ob2Var = (ob2) obj;
                ArrayList f1 = cm.f1();
                File file = (File) f1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(hwa.d0)) {
                    int size = f1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) f1.get(i);
                        if (file2.getAbsolutePath().startsWith(hwa.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    cm.f3(new yr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ob2Var));
                    break;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
                break;
            case 15:
                ((t81) obj).dismiss();
                break;
            case 16:
                ((nb1) ((u8) obj).b).s0(true);
                break;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 18:
                qc1 qc1Var = (qc1) ((o1) obj).b;
                try {
                    CameraView cameraView = qc1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, qc1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = qc1Var.d;
                if (cameraView2 != null) {
                    qc1Var.o0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 19:
                hd1 hd1Var = (hd1) obj;
                if (fk6.e(512)) {
                    hd1Var.invalidateSelf();
                    break;
                }
                break;
            case 20:
                ((pd1) obj).c.d0 = false;
                break;
            case 21:
                ((td1) obj).invalidateSelf();
                break;
            case 22:
                Runnable runnable = ((ke1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                le1 le1Var = (le1) obj;
                le1Var.h = null;
                le1Var.g = null;
                ((Runnable) le1Var.f).run();
                break;
            case 24:
                ch1 ch1Var = (ch1) obj;
                String str = ch1Var.r;
                if (str == null || str.length() > 0) {
                    ch1Var.n = true;
                    ch1Var.k0(ch1Var.w.size() <= 0);
                    ch1Var.n = false;
                    break;
                }
                break;
            case 25:
                uh1 uh1Var = (uh1) obj;
                if (uh1Var.W != -1) {
                    uh1Var.Y.getNotificationCenter().j(uh1Var.W);
                    uh1Var.W = -1;
                }
                if (g31.a) {
                    pj4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 26:
                ci1 ci1Var = ((bi1) obj).f;
                ci1Var.getNotificationCenter().j(ci1Var.O0);
                break;
            case 27:
                k10 k10Var = (k10) obj;
                Runnable runnable2 = (Runnable) k10Var.w;
                k10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 28:
                ((sd) obj).a(Boolean.FALSE);
                break;
            default:
                ((a) obj).invalidate();
                break;
        }
    }
}
