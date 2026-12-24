// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class bf1 extends m6a {
    public final /* synthetic */ df1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(df1 df1Var, Context context) {
        super(context);
        this.J = df1Var;
    }

    @Override // m6a
    public final void c() {
        cn.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        df1 df1Var = this.J;
        if (df1Var.R1) {
            df1Var.z(true, false);
        }
    }
}
