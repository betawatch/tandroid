// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tdb extends au3 {
    public final /* synthetic */ neb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdb(neb nebVar, Context context, boolean z) {
        super(context, z);
        this.f0 = nebVar;
    }

    @Override // au3
    public final void k0(boolean z) {
        neb nebVar = this.f0;
        nebVar.s1.b(nebVar.g1.getText());
        nebVar.s1.a(false, z, nebVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        ka9 ka9Var = this.f0.S0;
        if (ka9Var != null) {
            ka9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // au3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        neb nebVar = this.f0;
        nebVar.J0.setValue(isDual());
        nebVar.J0.setContentDescription(rf6.M0(isDual() ? 2131754882 : 2131754883, null));
        nebVar.e0(nebVar.B());
    }
}
