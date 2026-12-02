// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class tgb extends cu3 {
    public final /* synthetic */ ohb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgb(ohb ohbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ohbVar;
    }

    @Override // cu3
    public final void k0(boolean z) {
        ohb ohbVar = this.c0;
        ohbVar.p1.b(ohbVar.d1.getText());
        ohbVar.p1.a(false, z, ohbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        eb9 eb9Var = this.c0.P0;
        if (eb9Var != null) {
            eb9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // cu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        ohb ohbVar = this.c0;
        ohbVar.G0.setValue(isDual());
        ohbVar.G0.setContentDescription(pf6.M0(isDual() ? 2131754882 : 2131754883, null));
        ohbVar.e0(ohbVar.B());
    }
}
