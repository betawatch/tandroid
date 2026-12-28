// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i5a extends xo3 {
    public final /* synthetic */ zm3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ hm3 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5a(hm3 hm3Var, Activity activity, zm3 zm3Var, int i, int i2, qe3 qe3Var, boolean z, zm3 zm3Var2, Activity activity2) {
        super(activity, zm3Var, i, i2, qe3Var, z);
        this.O0 = hm3Var;
        this.M0 = zm3Var2;
        this.N0 = activity2;
    }

    @Override // of9
    public final void f() {
        sc8 sc8Var;
        int i = this.F0;
        super.f();
        hm3 hm3Var = this.O0;
        if (!hm3Var.O0 && (sc8Var = hm3Var.e0) != null) {
            sc8Var.B0(0);
            hm3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        hm3Var.f0.e(false, false);
    }
}
