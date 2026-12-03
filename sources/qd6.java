// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qd6 extends rd6 implements b76 {
    public final e76 e;
    public final /* synthetic */ rn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd6(rn7 rn7Var, e76 e76Var, zv7 zv7Var) {
        super(rn7Var, zv7Var);
        this.f = rn7Var;
        this.e = e76Var;
    }

    @Override // b76
    public final void b(e76 e76Var, u66 u66Var) {
        e76 e76Var2 = this.e;
        v66 v66Var = e76Var2.m().b;
        if (v66Var == v66.a) {
            this.f.h(this.a);
            return;
        }
        v66 v66Var2 = null;
        while (v66Var2 != v66Var) {
            a(e());
            v66Var2 = v66Var;
            v66Var = e76Var2.m().b;
        }
    }

    @Override // rd6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // rd6
    public final boolean d(e76 e76Var) {
        return this.e == e76Var;
    }

    @Override // rd6
    public final boolean e() {
        return this.e.m().b.compareTo(v66.d) >= 0;
    }
}
