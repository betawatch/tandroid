// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class kd1 extends mx9 {
    public final /* synthetic */ md1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd1(md1 md1Var, Context context) {
        super(context);
        this.G = md1Var;
    }

    @Override // mx9
    public final void c() {
        bm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        md1 md1Var = this.G;
        if (md1Var.O1) {
            md1Var.z(true, false);
        }
    }
}
