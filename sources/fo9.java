// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fo9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ ho9 a;

    public /* synthetic */ fo9(ho9 ho9Var) {
        this.a = ho9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ho9 ho9Var = this.a;
        go9 go9Var = ho9Var.a;
        if (ho9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(go9Var.getCameraSessionObject(), ho9Var.b, false, new fo9(ho9Var), new eo9(ho9Var, (byte) 1), go9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        ho9 ho9Var = this.a;
        ho9Var.d = currentTimeMillis;
        pm.r(ho9Var.h);
        if (ho9Var.y) {
            return;
        }
        if (j <= 1000) {
            ho9Var.a(false);
            return;
        }
        ho9Var.a.destroy(true, null);
        bq0 bq0Var = ho9Var.n;
        if (bq0Var != null) {
            bq0Var.a(ho9Var.b, str, Long.valueOf(j));
        }
    }
}
