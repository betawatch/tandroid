// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qm6 extends rm6 implements ag6 {
    public final dg6 e;
    public final /* synthetic */ xw7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm6(xw7 xw7Var, dg6 dg6Var, i68 i68Var) {
        super(xw7Var, i68Var);
        this.f = xw7Var;
        this.e = dg6Var;
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        dg6 dg6Var2 = this.e;
        uf6 uf6Var = dg6Var2.m().b;
        if (uf6Var == uf6.a) {
            this.f.h(this.a);
            return;
        }
        uf6 uf6Var2 = null;
        while (uf6Var2 != uf6Var) {
            a(e());
            uf6Var2 = uf6Var;
            uf6Var = dg6Var2.m().b;
        }
    }

    @Override // rm6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // rm6
    public final boolean d(dg6 dg6Var) {
        return this.e == dg6Var;
    }

    @Override // rm6
    public final boolean e() {
        return this.e.m().b.compareTo(uf6.d) >= 0;
    }
}
