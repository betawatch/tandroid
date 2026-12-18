// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class re0 implements wc1 {
    public final qe0[] a;

    public re0(qe0[] qe0VarArr) {
        this.a = qe0VarArr;
    }

    @Override // wc1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qe0 qe0Var : this.a) {
            tu3 tu3Var = qe0Var.f;
            if (tu3Var == null) {
                j36.e("handle");
                throw null;
            }
            tu3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
