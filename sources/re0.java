// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class re0 implements tb1 {
    public final qe0[] a;

    public re0(qe0[] qe0VarArr) {
        this.a = qe0VarArr;
    }

    @Override // tb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qe0 qe0Var : this.a) {
            er3 er3Var = qe0Var.f;
            if (er3Var == null) {
                lv5.f("handle");
                throw null;
            }
            er3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
