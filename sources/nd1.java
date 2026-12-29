// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nd1 extends py9 {
    public final /* synthetic */ pd1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd1(pd1 pd1Var, Context context) {
        super(context);
        this.J = pd1Var;
    }

    @Override // py9
    public final void c() {
        nm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        pd1 pd1Var = this.J;
        if (pd1Var.R1) {
            pd1Var.z(true, false);
        }
    }
}
