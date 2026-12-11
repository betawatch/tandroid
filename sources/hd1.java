// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hd1 extends cw9 {
    public final /* synthetic */ jd1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd1(jd1 jd1Var, Context context) {
        super(context);
        this.G = jd1Var;
    }

    @Override // cw9
    public final void c() {
        am.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        jd1 jd1Var = this.G;
        if (jd1Var.O1) {
            jd1Var.A(true, false);
        }
    }
}
