// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ hs9 a;

    public /* synthetic */ es9(hs9 hs9Var) {
        this.a = hs9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        hs9 hs9Var = this.a;
        fs9 fs9Var = hs9Var.a;
        if (hs9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(fs9Var.getCameraSessionObject(), hs9Var.b, false, new es9(hs9Var), new ds9(hs9Var, (byte) 1), fs9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        hs9 hs9Var = this.a;
        hs9Var.d = currentTimeMillis;
        hl.r(hs9Var.h);
        if (hs9Var.y) {
            return;
        }
        if (j <= 1000) {
            hs9Var.a(false);
            return;
        }
        hs9Var.a.destroy(true, null);
        qo0 qo0Var = hs9Var.n;
        if (qo0Var != null) {
            qo0Var.a(hs9Var.b, str, Long.valueOf(j));
        }
    }
}
