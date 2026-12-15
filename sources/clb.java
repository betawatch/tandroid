// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class clb extends bv3 {
    public final /* synthetic */ xlb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clb(xlb xlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = xlbVar;
    }

    @Override // bv3
    public final void k0(boolean z) {
        xlb xlbVar = this.c0;
        xlbVar.p1.b(xlbVar.d1.getText());
        xlbVar.p1.a(false, z, xlbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        we9 we9Var = this.c0.P0;
        if (we9Var != null) {
            we9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // bv3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        xlb xlbVar = this.c0;
        xlbVar.G0.setValue(isDual());
        xlbVar.G0.setContentDescription(ii6.M0(isDual() ? 2131754882 : 2131754883, null));
        xlbVar.e0(xlbVar.B());
    }
}
