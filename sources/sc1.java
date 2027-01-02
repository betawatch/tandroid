// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class sc1 extends ho9 {
    public final /* synthetic */ uc1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc1(uc1 uc1Var, Context context) {
        super(context);
        this.J = uc1Var;
    }

    @Override // ho9
    public final void c() {
        pm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        uc1 uc1Var = this.J;
        if (uc1Var.R1) {
            uc1Var.z(true, false);
        }
    }
}
