// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ px9 a;

    public /* synthetic */ nx9(px9 px9Var) {
        this.a = px9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        px9 px9Var = this.a;
        ox9 ox9Var = px9Var.a;
        if (px9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ox9Var.getCameraSessionObject(), px9Var.b, false, new nx9(px9Var), new mx9(px9Var, (byte) 1), ox9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        px9 px9Var = this.a;
        px9Var.d = currentTimeMillis;
        bm.r(px9Var.h);
        if (px9Var.y) {
            return;
        }
        if (j <= 1000) {
            px9Var.a(false);
            return;
        }
        px9Var.a.destroy(true, null);
        zp0 zp0Var = px9Var.n;
        if (zp0Var != null) {
            zp0Var.a(px9Var.b, str, Long.valueOf(j));
        }
    }
}
