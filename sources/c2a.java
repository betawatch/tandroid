// default package

import android.app.Activity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c2a extends xm3 {
    public final /* synthetic */ yk3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ fk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2a(fk3 fk3Var, Activity activity, yk3 yk3Var, int i, int i2, fd3 fd3Var, boolean z, yk3 yk3Var2, Activity activity2) {
        super(activity, yk3Var, i, i2, fd3Var, z);
        this.L0 = fk3Var;
        this.J0 = yk3Var2;
        this.K0 = activity2;
    }

    @Override // cc9
    public final void f() {
        c1a c1aVar;
        int i = this.C0;
        super.f();
        fk3 fk3Var = this.L0;
        if (!fk3Var.L0 && (c1aVar = fk3Var.b0) != null) {
            c1aVar.z0(0);
            fk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        fk3Var.c0.e(false, false);
    }
}
