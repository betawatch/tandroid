// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class gjb extends ku3 {
    public final /* synthetic */ bkb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjb(bkb bkbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = bkbVar;
    }

    @Override // ku3
    public final void k0(boolean z) {
        bkb bkbVar = this.c0;
        bkbVar.p1.b(bkbVar.d1.getText());
        bkbVar.p1.a(false, z, bkbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        qd9 qd9Var = this.c0.P0;
        if (qd9Var != null) {
            qd9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // ku3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        bkb bkbVar = this.c0;
        bkbVar.G0.setValue(isDual());
        bkbVar.G0.setContentDescription(jh6.M0(isDual() ? 2131754882 : 2131754883, null));
        bkbVar.e0(bkbVar.B());
    }
}
