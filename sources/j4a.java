// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j4a extends wn3 {
    public final /* synthetic */ xl3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ el3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4a(el3 el3Var, Activity activity, xl3 xl3Var, int i, int i2, ee3 ee3Var, boolean z, xl3 xl3Var2, Activity activity2) {
        super(activity, xl3Var, i, i2, ee3Var, z);
        this.L0 = el3Var;
        this.J0 = xl3Var2;
        this.K0 = activity2;
    }

    @Override // ie9
    public final void f() {
        j3a j3aVar;
        int i = this.C0;
        super.f();
        el3 el3Var = this.L0;
        if (!el3Var.L0 && (j3aVar = el3Var.b0) != null) {
            j3aVar.z0(0);
            el3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        el3Var.c0.e(false, false);
    }
}
