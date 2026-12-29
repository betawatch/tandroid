// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ny9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ py9 a;

    public /* synthetic */ ny9(py9 py9Var) {
        this.a = py9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        py9 py9Var = this.a;
        oy9 oy9Var = py9Var.a;
        if (py9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(oy9Var.getCameraSessionObject(), py9Var.b, false, new ny9(py9Var), new my9(py9Var, (byte) 1), oy9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        py9 py9Var = this.a;
        py9Var.d = currentTimeMillis;
        nm.r(py9Var.h);
        if (py9Var.y) {
            return;
        }
        if (j <= 1000) {
            py9Var.a(false);
            return;
        }
        py9Var.a.destroy(true, null);
        mq0 mq0Var = py9Var.n;
        if (mq0Var != null) {
            mq0Var.a(py9Var.b, str, Long.valueOf(j));
        }
    }
}
