// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b2a extends ym3 {
    public final /* synthetic */ yk3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ fk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2a(fk3 fk3Var, Activity activity, yk3 yk3Var, int i, int i2, fd3 fd3Var, boolean z, yk3 yk3Var2, Activity activity2) {
        super(activity, yk3Var, i, i2, fd3Var, z);
        this.L0 = fk3Var;
        this.J0 = yk3Var2;
        this.K0 = activity2;
    }

    @Override // bc9
    public final void f() {
        b1a b1aVar;
        int i = this.C0;
        super.f();
        fk3 fk3Var = this.L0;
        if (!fk3Var.L0 && (b1aVar = fk3Var.b0) != null) {
            b1aVar.z0(0);
            fk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        fk3Var.c0.e(false, false);
    }
}
