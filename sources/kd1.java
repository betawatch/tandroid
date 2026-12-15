// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class kd1 extends jx9 {
    public final /* synthetic */ md1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd1(md1 md1Var, Context context) {
        super(context);
        this.G = md1Var;
    }

    @Override // jx9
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
