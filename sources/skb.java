// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class skb extends yu3 {
    public final /* synthetic */ nlb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skb(nlb nlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = nlbVar;
    }

    @Override // yu3
    public final void k0(boolean z) {
        nlb nlbVar = this.c0;
        nlbVar.p1.b(nlbVar.d1.getText());
        nlbVar.p1.a(false, z, nlbVar.l0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        se9 se9Var = this.c0.P0;
        if (se9Var != null) {
            se9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // yu3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        nlb nlbVar = this.c0;
        nlbVar.G0.setValue(isDual());
        nlbVar.G0.setContentDescription(fi6.M0(isDual() ? 2131754882 : 2131754883, null));
        nlbVar.e0(nlbVar.B());
    }
}
