// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class hd1 extends kz9 {
    public final /* synthetic */ jd1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd1(jd1 jd1Var, Context context) {
        super(context);
        this.G = jd1Var;
    }

    @Override // kz9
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
