// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class cnb extends cv3 {
    public final /* synthetic */ xnb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnb(xnb xnbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = xnbVar;
    }

    @Override // cv3
    public final void k0(boolean z) {
        xnb xnbVar = this.c0;
        xnbVar.p1.b(xnbVar.d1.getText());
        xnbVar.p1.a(false, z, xnbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        tg9 tg9Var = this.c0.P0;
        if (tg9Var != null) {
            tg9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // cv3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        xnb xnbVar = this.c0;
        xnbVar.G0.setValue(isDual());
        xnbVar.G0.setContentDescription(wi6.M0(isDual() ? 2131754882 : 2131754883, null));
        xnbVar.e0(xnbVar.B());
    }
}
