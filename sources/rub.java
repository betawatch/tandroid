// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rub extends qy3 {
    public final /* synthetic */ lvb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rub(lvb lvbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = lvbVar;
    }

    @Override // qy3
    public final void k0(boolean z) {
        lvb lvbVar = this.f0;
        lvbVar.s1.b(lvbVar.g1.getText());
        lvbVar.s1.a(false, z, lvbVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        hn9 hn9Var = this.f0.S0;
        if (hn9Var != null) {
            hn9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // qy3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        lvb lvbVar = this.f0;
        lvbVar.J0.setValue(isDual());
        lvbVar.J0.setContentDescription(qo6.M0(isDual() ? 2131754882 : 2131754883, null));
        lvbVar.e0(lvbVar.B());
    }
}
