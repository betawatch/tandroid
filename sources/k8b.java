// default package

import android.content.Context;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k8b extends qs3 {
    public final /* synthetic */ e9b f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8b(e9b e9bVar, Context context, boolean z) {
        super(context, z);
        this.f0 = e9bVar;
    }

    @Override // qs3
    public final void k0(boolean z) {
        e9b e9bVar = this.f0;
        e9bVar.s1.b(e9bVar.g1.getText());
        e9bVar.s1.a(false, z, e9bVar.o0);
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void receivedAmplitude(double d) {
        u69 u69Var = this.f0.S0;
        if (u69Var != null) {
            u69Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override // qs3, org.telegram.messenger.camera.CameraView
    public final void toggleDual() {
        super.toggleDual();
        e9b e9bVar = this.f0;
        e9bVar.J0.setValue(isDual());
        e9bVar.J0.setContentDescription(md6.M0(isDual() ? 2131754882 : 2131754883, null));
        e9bVar.e0(e9bVar.B());
    }
}
