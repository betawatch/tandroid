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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ct0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bt0) obj).c();
                break;
            case 1:
                ((dt0) obj).a();
                break;
            case 2:
                ((et0) obj).a();
                break;
            case 3:
                iu0 iu0Var = (iu0) obj;
                if (iu0Var.isAttachedToWindow() && !iu0Var.c.canScrollVertically(1)) {
                    iu0Var.a();
                    break;
                }
                break;
            case 4:
                ((jw3) obj).requestFocus();
                break;
            case 5:
                v11.u(((rw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                ((ey0) obj).invalidate();
                break;
            case 7:
                ((po) obj).e();
                break;
            case 8:
                vy0 vy0Var = (vy0) ((co) obj).c;
                DialogInterface.OnDismissListener onDismissListener = vy0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vy0Var);
                }
                try {
                    vy0Var.F();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((oy0) obj).b.F();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 10:
                mz0 mz0Var = (mz0) obj;
                if (mz0Var.d() != null) {
                    mz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 11:
                ((pz0) obj).f();
                break;
            case 12:
                p11 p11Var = (p11) obj;
                p11Var.d.C();
                p11Var.a.quitSafely();
                break;
            case 13:
                e41 e41Var = ((v21) obj).b;
                i31 i31Var = e41Var.e;
                i31Var.transitionRunningEnter = false;
                i31Var.onEnterTransitionEnd();
                if (e41Var.v) {
                    e41Var.i(true);
                    break;
                }
                break;
            case 14:
                bm.g(((TL_account.TL_businessChatLink) obj).link);
                m41.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 15:
                m71 m71Var = (m71) obj;
                m71Var.d.clear();
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                m71Var.Z();
                m71Var.finishFragment();
                break;
            case 16:
                ka2 ka2Var = (ka2) obj;
                ArrayList f1 = bm.f1();
                File file = (File) f1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(bna.d0)) {
                    int size = f1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) f1.get(i);
                        if (file2.getAbsolutePath().startsWith(bna.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    bm.f3(new hr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ka2Var));
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((z71) obj).dismiss();
                break;
            case 18:
                ((ta1) ((t8) obj).b).l0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                wb1 wb1Var = (wb1) ((p1) obj).b;
                try {
                    CameraView cameraView = wb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, wb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                nc1 nc1Var = (nc1) obj;
                if (be6.e(512)) {
                    nc1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((vc1) obj).c.a0 = false;
                break;
            case 23:
                ((zc1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((qd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                rd1 rd1Var = (rd1) obj;
                rd1Var.h = null;
                rd1Var.g = null;
                ((Runnable) rd1Var.f).run();
                break;
            case 26:
                tf1 tf1Var = (tf1) obj;
                sf1 sf1Var = tf1Var.a;
                if (sf1Var != null) {
                    sf1Var.requestFocus();
                    bm.H3(tf1Var.a);
                    break;
                }
                break;
            case 27:
                gg1 gg1Var = (gg1) obj;
                String str = gg1Var.r;
                if (str == null || str.length() > 0) {
                    gg1Var.n = true;
                    gg1Var.d0(gg1Var.w.size() <= 0);
                    gg1Var.n = false;
                    break;
                }
                break;
            case 28:
                yg1 yg1Var = (yg1) obj;
                if (yg1Var.W != -1) {
                    yg1Var.Y.getNotificationCenter().j(yg1Var.W);
                    yg1Var.W = -1;
                }
                if (o21.a) {
                    mf4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                hh1 hh1Var = ((gh1) obj).f;
                hh1Var.getNotificationCenter().j(hh1Var.L0);
                break;
        }
    }
}
