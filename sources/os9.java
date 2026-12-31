// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class os9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ qs9 a;

    public /* synthetic */ os9(qs9 qs9Var) {
        this.a = qs9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        qs9 qs9Var = this.a;
        ps9 ps9Var = qs9Var.a;
        if (qs9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ps9Var.getCameraSessionObject(), qs9Var.b, false, new os9(qs9Var), new ns9(qs9Var, (byte) 1), ps9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        qs9 qs9Var = this.a;
        qs9Var.d = currentTimeMillis;
        pm.r(qs9Var.h);
        if (qs9Var.y) {
            return;
        }
        if (j <= 1000) {
            qs9Var.a(false);
            return;
        }
        qs9Var.a.destroy(true, null);
        eq0 eq0Var = qs9Var.n;
        if (eq0Var != null) {
            eq0Var.a(qs9Var.b, str, Long.valueOf(j));
        }
    }
}
