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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ts0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((us0) obj).a();
                break;
            case 1:
                yt0 yt0Var = (yt0) obj;
                if (yt0Var.isAttachedToWindow() && !yt0Var.c.canScrollVertically(1)) {
                    yt0Var.a();
                    break;
                }
                break;
            case 2:
                ((bw3) obj).requestFocus();
                break;
            case 3:
                l11.u(((hw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                ((ux0) obj).invalidate();
                break;
            case 5:
                ((co) obj).e();
                break;
            case 6:
                ly0 ly0Var = (ly0) ((qn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = ly0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ly0Var);
                }
                try {
                    ly0Var.E();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((ey0) obj).b.E();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 8:
                cz0 cz0Var = (cz0) obj;
                if (cz0Var.d() != null) {
                    cz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 9:
                ((fz0) obj).f();
                break;
            case 10:
                f11 f11Var = (f11) obj;
                f11Var.d.C();
                f11Var.a.quitSafely();
                break;
            case 11:
                u31 u31Var = ((l21) obj).b;
                y21 y21Var = u31Var.e;
                y21Var.transitionRunningEnter = false;
                y21Var.onEnterTransitionEnd();
                if (u31Var.v) {
                    u31Var.i(true);
                    break;
                }
                break;
            case 12:
                pl.g(((TL_account.TL_businessChatLink) obj).link);
                c41.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 13:
                c71 c71Var = (c71) obj;
                c71Var.d.clear();
                c71Var.getMessagesController().k4.h(c71Var.e, c71Var.d);
                c71Var.Z();
                c71Var.finishFragment();
                break;
            case 14:
                ba2 ba2Var = (ba2) obj;
                ArrayList e1 = pl.e1();
                File file = (File) e1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(tla.d0)) {
                    int size = e1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) e1.get(i);
                        if (file2.getAbsolutePath().startsWith(tla.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    pl.e3(new xq0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ba2Var));
                    break;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 15:
                ((p71) obj).dismiss();
                break;
            case 16:
                ((ja1) ((s8) obj).b).l0(true);
                break;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 18:
                mb1 mb1Var = (mb1) ((p1) obj).b;
                try {
                    CameraView cameraView = mb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, mb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = mb1Var.d;
                if (cameraView2 != null) {
                    mb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 19:
                dc1 dc1Var = (dc1) obj;
                if (rc6.e(512)) {
                    dc1Var.invalidateSelf();
                    break;
                }
                break;
            case 20:
                ((lc1) obj).c.a0 = false;
                break;
            case 21:
                ((pc1) obj).invalidateSelf();
                break;
            case 22:
                Runnable runnable = ((gd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                hd1 hd1Var = (hd1) obj;
                hd1Var.h = null;
                hd1Var.g = null;
                ((Runnable) hd1Var.f).run();
                break;
            case 24:
                jf1 jf1Var = (jf1) obj;
                if1 if1Var = jf1Var.a;
                if (if1Var != null) {
                    if1Var.requestFocus();
                    pl.G3(jf1Var.a);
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
                if (e21.a) {
                    ef4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 27:
                xg1 xg1Var = ((wg1) obj).f;
                xg1Var.getNotificationCenter().j(xg1Var.L0);
                break;
            case 28:
                u00 u00Var = (u00) obj;
                Runnable runnable2 = (Runnable) u00Var.w;
                u00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                ((tt) obj).a(Boolean.FALSE);
                break;
        }
    }
}
