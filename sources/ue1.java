// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ue1 extends e5a {
    public final /* synthetic */ we1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue1(we1 we1Var, Context context) {
        super(context);
        this.J = we1Var;
    }

    @Override // e5a
    public final void c() {
        an.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        we1 we1Var = this.J;
        if (we1Var.R1) {
            we1Var.z(true, false);
        }
    }
}
