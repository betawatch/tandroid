// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pib extends iu3 {
    public final /* synthetic */ kjb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pib(kjb kjbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = kjbVar;
    }

    @Override // iu3
    public final void k0(boolean z) {
        kjb kjbVar = this.c0;
        kjbVar.p1.b(kjbVar.d1.getText());
        kjbVar.p1.a(false, z, kjbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        uc9 uc9Var = this.c0.P0;
        if (uc9Var != null) {
            uc9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // iu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        kjb kjbVar = this.c0;
        kjbVar.G0.setValue(isDual());
        kjbVar.G0.setContentDescription(fg6.M0(isDual() ? 2131754882 : 2131754883, null));
        kjbVar.e0(kjbVar.B());
    }
}
