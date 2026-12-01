// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class kc1 extends kt9 {
    public final /* synthetic */ mc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(mc1 mc1Var, Context context) {
        super(context);
        this.G = mc1Var;
    }

    @Override // kt9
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
