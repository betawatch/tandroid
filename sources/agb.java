// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class agb extends it3 {
    public final /* synthetic */ vgb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agb(vgb vgbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = vgbVar;
    }

    @Override // it3
    public final void k0(boolean z) {
        vgb vgbVar = this.c0;
        vgbVar.p1.b(vgbVar.d1.getText());
        vgbVar.p1.a(false, z, vgbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        ma9 ma9Var = this.c0.P0;
        if (ma9Var != null) {
            ma9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // it3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        vgb vgbVar = this.c0;
        vgbVar.G0.setValue(isDual());
        vgbVar.G0.setContentDescription(ue6.M0(isDual() ? 2131754882 : 2131754883, null));
        vgbVar.e0(vgbVar.B());
    }
}
