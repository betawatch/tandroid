// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class stb extends py3 {
    public final /* synthetic */ nub f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public stb(nub nubVar, Context context, boolean z) {
        super(context, z);
        this.f0 = nubVar;
    }

    @Override // py3
    public final void k0(boolean z) {
        nub nubVar = this.f0;
        nubVar.s1.b(nubVar.g1.getText());
        nubVar.s1.a(false, z, nubVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        im9 im9Var = this.f0.S0;
        if (im9Var != null) {
            im9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // py3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        nub nubVar = this.f0;
        nubVar.J0.setValue(isDual());
        nubVar.J0.setContentDescription(oo6.M0(isDual() ? 2131754882 : 2131754883, null));
        nubVar.e0(nubVar.B());
    }
}
