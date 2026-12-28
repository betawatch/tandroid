// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mg6 extends ng6 implements aa6 {
    public final da6 e;
    public final /* synthetic */ hq7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg6(hq7 hq7Var, da6 da6Var, pz7 pz7Var) {
        super(hq7Var, pz7Var);
        this.f = hq7Var;
        this.e = da6Var;
    }

    @Override // aa6
    public final void b(da6 da6Var, t96 t96Var) {
        da6 da6Var2 = this.e;
        u96 u96Var = da6Var2.m().b;
        if (u96Var == u96.a) {
            this.f.h(this.a);
            return;
        }
        u96 u96Var2 = null;
        while (u96Var2 != u96Var) {
            a(e());
            u96Var2 = u96Var;
            u96Var = da6Var2.m().b;
        }
    }

    @Override // ng6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // ng6
    public final boolean d(da6 da6Var) {
        return this.e == da6Var;
    }

    @Override // ng6
    public final boolean e() {
        return this.e.m().b.compareTo(u96.d) >= 0;
    }
}
