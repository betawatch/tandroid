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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hu3) obj).requestFocus();
                break;
            case 1:
                n01.u(((jv0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 2:
                ((ww0) obj).invalidate();
                break;
            case 3:
                ((on) obj).e();
                break;
            case 4:
                nx0 nx0Var = (nx0) ((cn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = nx0Var.I0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(nx0Var);
                }
                try {
                    nx0Var.H();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 5:
                try {
                    ((gx0) obj).b.H();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 6:
                ey0 ey0Var = (ey0) obj;
                if (ey0Var.d() != null) {
                    ey0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 7:
                ((hy0) obj).f();
                break;
            case 8:
                h01 h01Var = (h01) obj;
                h01Var.d.C();
                h01Var.a.quitSafely();
                break;
            case 9:
                w21 w21Var = ((n11) obj).b;
                a21 a21Var = w21Var.e;
                a21Var.transitionRunningEnter = false;
                a21Var.onEnterTransitionEnd();
                if (w21Var.v) {
                    w21Var.i(true);
                    break;
                }
                break;
            case 10:
                gl.g(((TL_account.TL_businessChatLink) obj).link);
                e31.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 11:
                e61 e61Var = (e61) obj;
                e61Var.d.clear();
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                e61Var.X();
                e61Var.finishFragment();
                break;
            case 12:
                t82 t82Var = (t82) obj;
                ArrayList d1 = gl.d1();
                File file = (File) d1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(kha.e0)) {
                    int size = d1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) d1.get(i);
                        if (file2.getAbsolutePath().startsWith(kha.e0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    gl.d3(new zp0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), t82Var));
                    break;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
                break;
            case 13:
                ((r61) obj).dismiss();
                break;
            case 14:
                ((k91) ((r8) obj).b).j0(true);
                break;
            case 15:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 16:
                na1 na1Var = (na1) ((p1) obj).b;
                try {
                    CameraView cameraView = na1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, na1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = na1Var.d;
                if (cameraView2 != null) {
                    na1Var.f0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 17:
                eb1 eb1Var = (eb1) obj;
                if (l96.e(512)) {
                    eb1Var.invalidateSelf();
                    break;
                }
                break;
            case 18:
                ((nb1) obj).c.a0 = false;
                break;
            case 19:
                ((rb1) obj).invalidateSelf();
                break;
            case 20:
                Runnable runnable = ((ic1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 21:
                ce4 ce4Var = (ce4) obj;
                ce4Var.g = null;
                ce4Var.f = null;
                ((Runnable) ce4Var.e).run();
                break;
            case 22:
                ke1 ke1Var = (ke1) obj;
                je1 je1Var = ke1Var.a;
                if (je1Var != null) {
                    je1Var.requestFocus();
                    gl.F3(ke1Var.a);
                    break;
                }
                break;
            case 23:
                xe1 xe1Var = (xe1) obj;
                String str = xe1Var.r;
                if (str == null || str.length() > 0) {
                    xe1Var.n = true;
                    xe1Var.b0(xe1Var.w.size() <= 0);
                    xe1Var.n = false;
                    break;
                }
                break;
            case 24:
                pf1 pf1Var = (pf1) obj;
                if (pf1Var.W != -1) {
                    pf1Var.Y.getNotificationCenter().j(pf1Var.W);
                    pf1Var.W = -1;
                }
                if (g11.a) {
                    yc4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 25:
                yf1 yf1Var = ((xf1) obj).f;
                yf1Var.getNotificationCenter().j(yf1Var.L0);
                break;
            case 26:
                uz uzVar = (uz) obj;
                Runnable runnable2 = (Runnable) uzVar.w;
                uzVar.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 27:
                ((ft) obj).a(Boolean.FALSE);
                break;
            case 28:
                ((a) obj).invalidate();
                break;
            default:
                ((a8) obj).performClick();
                break;
        }
    }
}
