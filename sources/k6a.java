// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k6a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ m6a a;

    public /* synthetic */ k6a(m6a m6aVar) {
        this.a = m6aVar;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        m6a m6aVar = this.a;
        l6a l6aVar = m6aVar.a;
        if (m6aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(l6aVar.getCameraSessionObject(), m6aVar.b, false, new k6a(m6aVar), new j6a(m6aVar, (byte) 1), l6aVar, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        m6a m6aVar = this.a;
        m6aVar.d = currentTimeMillis;
        cn.r(m6aVar.h);
        if (m6aVar.y) {
            return;
        }
        if (j <= 1000) {
            m6aVar.a(false);
            return;
        }
        m6aVar.a.destroy(true, null);
        pr0 pr0Var = m6aVar.n;
        if (pr0Var != null) {
            pr0Var.a(m6aVar.b, str, Long.valueOf(j));
        }
    }
}
