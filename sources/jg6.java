// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jg6 extends kg6 implements u96 {
    public final x96 e;
    public final /* synthetic */ cq7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg6(cq7 cq7Var, x96 x96Var, iz7 iz7Var) {
        super(cq7Var, iz7Var);
        this.f = cq7Var;
        this.e = x96Var;
    }

    @Override // u96
    public final void b(x96 x96Var, n96 n96Var) {
        x96 x96Var2 = this.e;
        o96 o96Var = x96Var2.m().b;
        if (o96Var == o96.a) {
            this.f.h(this.a);
            return;
        }
        o96 o96Var2 = null;
        while (o96Var2 != o96Var) {
            a(e());
            o96Var2 = o96Var;
            o96Var = x96Var2.m().b;
        }
    }

    @Override // kg6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // kg6
    public final boolean d(x96 x96Var) {
        return this.e == x96Var;
    }

    @Override // kg6
    public final boolean e() {
        return this.e.m().b.compareTo(o96.d) >= 0;
    }
}
