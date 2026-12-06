// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cd1 extends qv9 {
    public final /* synthetic */ ed1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd1(ed1 ed1Var, Context context) {
        super(context);
        this.G = ed1Var;
    }

    @Override // qv9
    public final void c() {
        ul.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        ed1 ed1Var = this.G;
        if (ed1Var.O1) {
            ed1Var.z(true, false);
        }
    }
}
