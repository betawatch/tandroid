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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                ((n04) obj).requestFocus();
                break;
            case 5:
                f31.u(((yx0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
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
                    lk4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((wz0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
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
                y21 y21Var = (y21) obj;
                y21Var.d.C();
                y21Var.a.quitSafely();
                break;
            case 13:
                p51 p51Var = ((g41) obj).b;
                t41 t41Var = p51Var.e;
                t41Var.transitionRunningEnter = false;
                t41Var.onEnterTransitionEnd();
                if (p51Var.v) {
                    p51Var.i(true);
                    break;
                }
                break;
            case 14:
                an.g(((TL_account.TL_businessChatLink) obj).link);
                w51.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                z81 z81Var = (z81) obj;
                z81Var.d.clear();
                z81Var.getMessagesController().n4.h(z81Var.e, z81Var.d);
                z81Var.h0();
                z81Var.finishFragment();
                break;
            case 16:
                gc2 gc2Var = (gc2) obj;
                ArrayList g1 = an.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(pwa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(pwa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    an.h3(new ts0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), gc2Var));
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((m91) obj).dismiss();
                break;
            case 18:
                ((fc1) ((u8) obj).b).t0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                id1 id1Var = (id1) ((o1) obj).b;
                try {
                    CameraView cameraView = id1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, id1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = id1Var.d;
                if (cameraView2 != null) {
                    id1Var.p0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                zd1 zd1Var = (zd1) obj;
                if (gl6.e(512)) {
                    zd1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((he1) obj).c.d0 = false;
                break;
            case 23:
                ((le1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((df1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                ef1 ef1Var = (ef1) obj;
                ef1Var.h = null;
                ef1Var.g = null;
                ((Runnable) ef1Var.f).run();
                break;
            case 26:
                th1 th1Var = (th1) obj;
                String str = th1Var.r;
                if (str == null || str.length() > 0) {
                    th1Var.n = true;
                    th1Var.l0(th1Var.w.size() <= 0);
                    th1Var.n = false;
                    break;
                }
                break;
            case 27:
                li1 li1Var = (li1) obj;
                if (li1Var.W != -1) {
                    li1Var.Y.getNotificationCenter().j(li1Var.W);
                    li1Var.W = -1;
                }
                if (z31.a) {
                    lk4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                ti1 ti1Var = ((si1) obj).f;
                ti1Var.getNotificationCenter().j(ti1Var.O0);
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
