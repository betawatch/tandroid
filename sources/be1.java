// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class be1 extends x4a {
    public final /* synthetic */ de1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be1(de1 de1Var, Context context) {
        super(context);
        this.J = de1Var;
    }

    @Override // x4a
    public final void c() {
        cm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        de1 de1Var = this.J;
        if (de1Var.R1) {
            de1Var.z(true, false);
        }
    }
}
