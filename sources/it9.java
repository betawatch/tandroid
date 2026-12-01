// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ kt9 a;

    public /* synthetic */ it9(kt9 kt9Var) {
        this.a = kt9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        kt9 kt9Var = this.a;
        jt9 jt9Var = kt9Var.a;
        if (kt9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(jt9Var.getCameraSessionObject(), kt9Var.b, false, new it9(kt9Var), new ht9(kt9Var, (byte) 1), jt9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        kt9 kt9Var = this.a;
        kt9Var.d = currentTimeMillis;
        gl.r(kt9Var.h);
        if (kt9Var.y) {
            return;
        }
        if (j <= 1000) {
            kt9Var.a(false);
            return;
        }
        kt9Var.a.destroy(true, null);
        bp0 bp0Var = kt9Var.n;
        if (bp0Var != null) {
            bp0Var.a(kt9Var.b, str, Long.valueOf(j));
        }
    }
}
