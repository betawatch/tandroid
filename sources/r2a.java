// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r2a extends qn3 {
    public final /* synthetic */ rl3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ yk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2a(yk3 yk3Var, Activity activity, rl3 rl3Var, int i, int i2, yd3 yd3Var, boolean z, rl3 rl3Var2, Activity activity2) {
        super(activity, rl3Var, i, i2, yd3Var, z);
        this.L0 = yk3Var;
        this.J0 = rl3Var2;
        this.K0 = activity2;
    }

    @Override // rc9
    public final void f() {
        r1a r1aVar;
        int i = this.C0;
        super.f();
        yk3 yk3Var = this.L0;
        if (!yk3Var.L0 && (r1aVar = yk3Var.b0) != null) {
            r1aVar.z0(0);
            yk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        yk3Var.c0.e(false, false);
    }
}
