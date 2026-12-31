// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cd6 extends dd6 implements t66 {
    public final w66 e;
    public final /* synthetic */ hn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd6(hn7 hn7Var, w66 w66Var, ow7 ow7Var) {
        super(hn7Var, ow7Var);
        this.f = hn7Var;
        this.e = w66Var;
    }

    @Override // t66
    public final void b(w66 w66Var, m66 m66Var) {
        w66 w66Var2 = this.e;
        n66 n66Var = w66Var2.m().b;
        if (n66Var == n66.a) {
            this.f.h(this.a);
            return;
        }
        n66 n66Var2 = null;
        while (n66Var2 != n66Var) {
            a(e());
            n66Var2 = n66Var;
            n66Var = w66Var2.m().b;
        }
    }

    @Override // dd6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // dd6
    public final boolean d(w66 w66Var) {
        return this.e == w66Var;
    }

    @Override // dd6
    public final boolean e() {
        return this.e.m().b.compareTo(n66.d) >= 0;
    }
}
