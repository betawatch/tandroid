// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s2a extends qn3 {
    public final /* synthetic */ rl3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ yk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2a(yk3 yk3Var, Activity activity, rl3 rl3Var, int i, int i2, yd3 yd3Var, boolean z, rl3 rl3Var2, Activity activity2) {
        super(activity, rl3Var, i, i2, yd3Var, z);
        this.L0 = yk3Var;
        this.J0 = rl3Var2;
        this.K0 = activity2;
    }

    @Override // sc9
    public final void f() {
        s1a s1aVar;
        int i = this.C0;
        super.f();
        yk3 yk3Var = this.L0;
        if (!yk3Var.L0 && (s1aVar = yk3Var.b0) != null) {
            s1aVar.z0(0);
            yk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        yk3Var.c0.e(false, false);
    }
}
