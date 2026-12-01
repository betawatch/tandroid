// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kc1 extends jt9 {
    public final /* synthetic */ mc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(mc1 mc1Var, Context context) {
        super(context);
        this.G = mc1Var;
    }

    @Override // jt9
    public final void c() {
        gl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        mc1 mc1Var = this.G;
        if (mc1Var.O1) {
            mc1Var.z(true, false);
        }
    }
}
