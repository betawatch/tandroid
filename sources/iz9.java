// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iz9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ kz9 a;

    public /* synthetic */ iz9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        kz9 kz9Var = this.a;
        jz9 jz9Var = kz9Var.a;
        if (kz9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(jz9Var.getCameraSessionObject(), kz9Var.b, false, new iz9(kz9Var), new hz9(kz9Var, (byte) 1), jz9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        kz9 kz9Var = this.a;
        kz9Var.d = currentTimeMillis;
        bm.r(kz9Var.h);
        if (kz9Var.y) {
            return;
        }
        if (j <= 1000) {
            kz9Var.a(false);
            return;
        }
        kz9Var.a.destroy(true, null);
        xp0 xp0Var = kz9Var.n;
        if (xp0Var != null) {
            xp0Var.a(kz9Var.b, str, Long.valueOf(j));
        }
    }
}
