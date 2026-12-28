// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class md1 extends vw9 {
    public final /* synthetic */ od1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md1(od1 od1Var, Context context) {
        super(context);
        this.J = od1Var;
    }

    @Override // vw9
    public final void c() {
        nm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        od1 od1Var = this.J;
        if (od1Var.R1) {
            od1Var.z(true, false);
        }
    }
}
