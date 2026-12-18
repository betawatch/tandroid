// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ql6 extends rl6 implements bf6 {
    public final ef6 e;
    public final /* synthetic */ ew7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql6(ew7 ew7Var, ef6 ef6Var, m58 m58Var) {
        super(ew7Var, m58Var);
        this.f = ew7Var;
        this.e = ef6Var;
    }

    @Override // bf6
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        ef6 ef6Var2 = this.e;
        ve6 ve6Var = ef6Var2.m().b;
        if (ve6Var == ve6.a) {
            this.f.h(this.a);
            return;
        }
        ve6 ve6Var2 = null;
        while (ve6Var2 != ve6Var) {
            a(e());
            ve6Var2 = ve6Var;
            ve6Var = ef6Var2.m().b;
        }
    }

    @Override // rl6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // rl6
    public final boolean d(ef6 ef6Var) {
        return this.e == ef6Var;
    }

    @Override // rl6
    public final boolean e() {
        return this.e.m().b.compareTo(ve6.d) >= 0;
    }
}
