// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dfa extends yr3 {
    public final /* synthetic */ zp3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ gp3 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfa(gp3 gp3Var, Activity activity, zp3 zp3Var, int i, int i2, lh3 lh3Var, boolean z, zp3 zp3Var2, Activity activity2) {
        super(activity, zp3Var, i, i2, lh3Var, z);
        this.O0 = gp3Var;
        this.M0 = zp3Var2;
        this.N0 = activity2;
    }

    @Override // to9
    public final void f() {
        tda tdaVar;
        int i = this.F0;
        super.f();
        gp3 gp3Var = this.O0;
        if (!gp3Var.O0 && (tdaVar = gp3Var.e0) != null) {
            tdaVar.B0(0);
            gp3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        gp3Var.f0.e(false, false);
    }
}
