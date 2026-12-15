// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d6a extends lo3 {
    public final /* synthetic */ om3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ vl3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6a(vl3 vl3Var, Activity activity, om3 om3Var, int i, int i2, ve3 ve3Var, boolean z, om3 om3Var2, Activity activity2) {
        super(activity, om3Var, i, i2, ve3Var, z);
        this.L0 = vl3Var;
        this.J0 = om3Var2;
        this.K0 = activity2;
    }

    @Override // jg9
    public final void f() {
        xc9 xc9Var;
        int i = this.C0;
        super.f();
        vl3 vl3Var = this.L0;
        if (!vl3Var.L0 && (xc9Var = vl3Var.b0) != null) {
            xc9Var.A0(0);
            vl3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        vl3Var.c0.e(false, false);
    }
}
