// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sz9 extends dm3 {
    public final /* synthetic */ dk3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ kj3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz9(kj3 kj3Var, Activity activity, dk3 dk3Var, int i, int i2, ic3 ic3Var, boolean z, dk3 dk3Var2, Activity activity2) {
        super(activity, dk3Var, i, i2, ic3Var, z);
        this.L0 = kj3Var;
        this.J0 = dk3Var2;
        this.K0 = activity2;
    }

    @Override // r99
    public final void f() {
        ry9 ry9Var;
        int i = this.C0;
        super.f();
        kj3 kj3Var = this.L0;
        if (!kj3Var.L0 && (ry9Var = kj3Var.b0) != null) {
            ry9Var.y0(0);
            kj3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        kj3Var.c0.e(false, false);
    }
}
