// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ jt9 a;

    public /* synthetic */ ht9(jt9 jt9Var) {
        this.a = jt9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        jt9 jt9Var = this.a;
        it9 it9Var = jt9Var.a;
        if (jt9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(it9Var.getCameraSessionObject(), jt9Var.b, false, new ht9(jt9Var), new gt9(jt9Var, (byte) 1), it9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        jt9 jt9Var = this.a;
        jt9Var.d = currentTimeMillis;
        gl.r(jt9Var.h);
        if (jt9Var.y) {
            return;
        }
        if (j <= 1000) {
            jt9Var.a(false);
            return;
        }
        jt9Var.a.destroy(true, null);
        bp0 bp0Var = jt9Var.n;
        if (bp0Var != null) {
            bp0Var.a(jt9Var.b, str, Long.valueOf(j));
        }
    }
}
