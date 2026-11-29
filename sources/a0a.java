// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a0a extends an3 {
    public final /* synthetic */ bl3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ hk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0a(hk3 hk3Var, Activity activity, bl3 bl3Var, int i, int i2, hd3 hd3Var, boolean z, bl3 bl3Var2, Activity activity2) {
        super(activity, bl3Var, i, i2, hd3Var, z);
        this.L0 = hk3Var;
        this.J0 = bl3Var2;
        this.K0 = activity2;
    }

    @Override // aa9
    public final void f() {
        az9 az9Var;
        int i = this.C0;
        super.f();
        hk3 hk3Var = this.L0;
        if (!hk3Var.L0 && (az9Var = hk3Var.b0) != null) {
            az9Var.x0(0);
            hk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        hk3Var.c0.e(false, false);
    }
}
