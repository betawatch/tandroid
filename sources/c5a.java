// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c5a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ e5a a;

    public /* synthetic */ c5a(e5a e5aVar) {
        this.a = e5aVar;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        e5a e5aVar = this.a;
        d5a d5aVar = e5aVar.a;
        if (e5aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(d5aVar.getCameraSessionObject(), e5aVar.b, false, new c5a(e5aVar), new b5a(e5aVar, (byte) 1), d5aVar, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        e5a e5aVar = this.a;
        e5aVar.d = currentTimeMillis;
        an.r(e5aVar.h);
        if (e5aVar.y) {
            return;
        }
        if (j <= 1000) {
            e5aVar.a(false);
            return;
        }
        e5aVar.a.destroy(true, null);
        kr0 kr0Var = e5aVar.n;
        if (kr0Var != null) {
            kr0Var.a(e5aVar.b, str, Long.valueOf(j));
        }
    }
}
