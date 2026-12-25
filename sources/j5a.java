// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class j5a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ l5a a;

    public /* synthetic */ j5a(l5a l5aVar) {
        this.a = l5aVar;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        l5a l5aVar = this.a;
        k5a k5aVar = l5aVar.a;
        if (l5aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(k5aVar.getCameraSessionObject(), l5aVar.b, false, new j5a(l5aVar), new i5a(l5aVar, (byte) 1), k5aVar, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        l5a l5aVar = this.a;
        l5aVar.d = currentTimeMillis;
        cn.r(l5aVar.h);
        if (l5aVar.y) {
            return;
        }
        if (j <= 1000) {
            l5aVar.a(false);
            return;
        }
        l5aVar.a.destroy(true, null);
        or0 or0Var = l5aVar.n;
        if (or0Var != null) {
            or0Var.a(l5aVar.b, str, Long.valueOf(j));
        }
    }
}
