// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ ir9 a;

    public /* synthetic */ gr9(ir9 ir9Var) {
        this.a = ir9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ir9 ir9Var = this.a;
        hr9 hr9Var = ir9Var.a;
        if (ir9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(hr9Var.getCameraSessionObject(), ir9Var.b, false, new gr9(ir9Var), new fr9(ir9Var, (byte) 1), hr9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        ir9 ir9Var = this.a;
        ir9Var.d = currentTimeMillis;
        hm.r(ir9Var.h);
        if (ir9Var.y) {
            return;
        }
        if (j <= 1000) {
            ir9Var.a(false);
            return;
        }
        ir9Var.a.destroy(true, null);
        qp0 qp0Var = ir9Var.n;
        if (qp0Var != null) {
            qp0Var.a(ir9Var.b, str, Long.valueOf(j));
        }
    }
}
