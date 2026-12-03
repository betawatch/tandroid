// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class sgb extends cu3 {
    public final /* synthetic */ nhb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgb(nhb nhbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = nhbVar;
    }

    @Override // cu3
    public final void k0(boolean z) {
        nhb nhbVar = this.c0;
        nhbVar.p1.b(nhbVar.d1.getText());
        nhbVar.p1.a(false, z, nhbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        db9 db9Var = this.c0.P0;
        if (db9Var != null) {
            db9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // cu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        nhb nhbVar = this.c0;
        nhbVar.G0.setValue(isDual());
        nhbVar.G0.setContentDescription(of6.M0(isDual() ? 2131754882 : 2131754883, null));
        nhbVar.e0(nhbVar.B());
    }
}
