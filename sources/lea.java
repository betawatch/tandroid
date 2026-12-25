// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lea extends cs3 {
    public final /* synthetic */ eq3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ lp3 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lea(lp3 lp3Var, Activity activity, eq3 eq3Var, int i, int i2, rh3 rh3Var, boolean z, eq3 eq3Var2, Activity activity2) {
        super(activity, eq3Var, i, i2, rh3Var, z);
        this.O0 = lp3Var;
        this.M0 = eq3Var2;
        this.N0 = activity2;
    }

    @Override // zn9
    public final void f() {
        bda bdaVar;
        int i = this.F0;
        super.f();
        lp3 lp3Var = this.O0;
        if (!lp3Var.O0 && (bdaVar = lp3Var.e0) != null) {
            bdaVar.B0(0);
            lp3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        lp3Var.f0.e(false, false);
    }
}
