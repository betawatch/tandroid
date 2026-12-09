// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ljb extends mu3 {
    public final /* synthetic */ gkb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljb(gkb gkbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = gkbVar;
    }

    @Override // mu3
    public final void k0(boolean z) {
        gkb gkbVar = this.c0;
        gkbVar.p1.b(gkbVar.d1.getText());
        gkbVar.p1.a(false, z, gkbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        zd9 zd9Var = this.c0.P0;
        if (zd9Var != null) {
            zd9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // mu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        gkb gkbVar = this.c0;
        gkbVar.G0.setValue(isDual());
        gkbVar.G0.setContentDescription(kh6.M0(isDual() ? 2131754882 : 2131754883, null));
        gkbVar.e0(gkbVar.B());
    }
}
