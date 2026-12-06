// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ qv9 a;

    public /* synthetic */ ov9(qv9 qv9Var) {
        this.a = qv9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        qv9 qv9Var = this.a;
        pv9 pv9Var = qv9Var.a;
        if (qv9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(pv9Var.getCameraSessionObject(), qv9Var.b, false, new ov9(qv9Var), new nv9(qv9Var, (byte) 1), pv9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        qv9 qv9Var = this.a;
        qv9Var.d = currentTimeMillis;
        ul.r(qv9Var.h);
        if (qv9Var.y) {
            return;
        }
        if (j <= 1000) {
            qv9Var.a(false);
            return;
        }
        qv9Var.a.destroy(true, null);
        tp0 tp0Var = qv9Var.n;
        if (tp0Var != null) {
            tp0Var.a(qv9Var.b, str, Long.valueOf(j));
        }
    }
}
