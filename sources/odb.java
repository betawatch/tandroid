// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class odb extends ks3 {
    public final /* synthetic */ jeb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odb(jeb jebVar, Context context, boolean z) {
        super(context, z);
        this.c0 = jebVar;
    }

    @Override // ks3
    public final void k0(boolean z) {
        jeb jebVar = this.c0;
        jebVar.p1.b(jebVar.d1.getText());
        jebVar.p1.a(false, z, jebVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        c89 c89Var = this.c0.P0;
        if (c89Var != null) {
            c89Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // ks3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        jeb jebVar = this.c0;
        jebVar.G0.setValue(isDual());
        jebVar.G0.setContentDescription(sc6.M0(isDual() ? 2131754882 : 2131754883, null));
        jebVar.e0(jebVar.B());
    }
}
