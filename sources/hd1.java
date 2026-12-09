// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class hd1 extends mw9 {
    public final /* synthetic */ jd1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd1(jd1 jd1Var, Context context) {
        super(context);
        this.G = jd1Var;
    }

    @Override // mw9
    public final void c() {
        bm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        jd1 jd1Var = this.G;
        if (jd1Var.O1) {
            jd1Var.z(true, false);
        }
    }
}
