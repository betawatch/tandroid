// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ mx9 a;

    public /* synthetic */ kx9(mx9 mx9Var) {
        this.a = mx9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        mx9 mx9Var = this.a;
        lx9 lx9Var = mx9Var.a;
        if (mx9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(lx9Var.getCameraSessionObject(), mx9Var.b, false, new kx9(mx9Var), new jx9(mx9Var, (byte) 1), lx9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        mx9 mx9Var = this.a;
        mx9Var.d = currentTimeMillis;
        bm.r(mx9Var.h);
        if (mx9Var.y) {
            return;
        }
        if (j <= 1000) {
            mx9Var.a(false);
            return;
        }
        mx9Var.a.destroy(true, null);
        zp0 zp0Var = mx9Var.n;
        if (zp0Var != null) {
            zp0Var.a(mx9Var.b, str, Long.valueOf(j));
        }
    }
}
