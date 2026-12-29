// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qg6 extends rg6 implements ea6 {
    public final ha6 e;
    public final /* synthetic */ mr7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg6(mr7 mr7Var, ha6 ha6Var, v08 v08Var) {
        super(mr7Var, v08Var);
        this.f = mr7Var;
        this.e = ha6Var;
    }

    @Override // ea6
    public final void b(ha6 ha6Var, x96 x96Var) {
        ha6 ha6Var2 = this.e;
        y96 y96Var = ha6Var2.m().b;
        if (y96Var == y96.a) {
            this.f.h(this.a);
            return;
        }
        y96 y96Var2 = null;
        while (y96Var2 != y96Var) {
            a(e());
            y96Var2 = y96Var;
            y96Var = ha6Var2.m().b;
        }
    }

    @Override // rg6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // rg6
    public final boolean d(ha6 ha6Var) {
        return this.e == ha6Var;
    }

    @Override // rg6
    public final boolean e() {
        return this.e.m().b.compareTo(y96.d) >= 0;
    }
}
