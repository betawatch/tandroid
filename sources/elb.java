// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class elb extends bv3 {
    public final /* synthetic */ zlb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elb(zlb zlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = zlbVar;
    }

    @Override // bv3
    public final void k0(boolean z) {
        zlb zlbVar = this.c0;
        zlbVar.p1.b(zlbVar.d1.getText());
        zlbVar.p1.a(false, z, zlbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        ye9 ye9Var = this.c0.P0;
        if (ye9Var != null) {
            ye9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // bv3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        zlb zlbVar = this.c0;
        zlbVar.G0.setValue(isDual());
        zlbVar.G0.setContentDescription(ki6.M0(isDual() ? 2131754882 : 2131754883, null));
        zlbVar.e0(zlbVar.B());
    }
}
