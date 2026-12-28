// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cjb extends pv3 {
    public final /* synthetic */ xjb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjb(xjb xjbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = xjbVar;
    }

    @Override // pv3
    public final void k0(boolean z) {
        xjb xjbVar = this.f0;
        xjbVar.s1.b(xjbVar.g1.getText());
        xjbVar.s1.a(false, z, xjbVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        de9 de9Var = this.f0.S0;
        if (de9Var != null) {
            de9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // pv3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        xjb xjbVar = this.f0;
        xjbVar.J0.setValue(isDual());
        xjbVar.J0.setContentDescription(ki6.M0(isDual() ? 2131754882 : 2131754883, null));
        xjbVar.e0(xjbVar.B());
    }
}
