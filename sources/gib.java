// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gib extends eu3 {
    public final /* synthetic */ bjb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gib(bjb bjbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = bjbVar;
    }

    @Override // eu3
    public final void k0(boolean z) {
        bjb bjbVar = this.c0;
        bjbVar.p1.b(bjbVar.d1.getText());
        bjbVar.p1.a(false, z, bjbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        lc9 lc9Var = this.c0.P0;
        if (lc9Var != null) {
            lc9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // eu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        bjb bjbVar = this.c0;
        bjbVar.G0.setValue(isDual());
        bjbVar.G0.setContentDescription(ag6.M0(isDual() ? 2131754882 : 2131754883, null));
        bjbVar.e0(bjbVar.B());
    }
}
