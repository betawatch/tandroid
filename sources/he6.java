// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class he6 extends ie6 implements r76 {
    public final u76 e;
    public final /* synthetic */ jo7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he6(jo7 jo7Var, u76 u76Var, qx7 qx7Var) {
        super(jo7Var, qx7Var);
        this.f = jo7Var;
        this.e = u76Var;
    }

    @Override // r76
    public final void b(u76 u76Var, k76 k76Var) {
        u76 u76Var2 = this.e;
        l76 l76Var = u76Var2.m().b;
        if (l76Var == l76.a) {
            this.f.h(this.a);
            return;
        }
        l76 l76Var2 = null;
        while (l76Var2 != l76Var) {
            a(e());
            l76Var2 = l76Var;
            l76Var = u76Var2.m().b;
        }
    }

    @Override // ie6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // ie6
    public final boolean d(u76 u76Var) {
        return this.e == u76Var;
    }

    @Override // ie6
    public final boolean e() {
        return this.e.m().b.compareTo(l76.d) >= 0;
    }
}
