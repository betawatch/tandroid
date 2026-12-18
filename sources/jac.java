// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jac implements o9a {
    public final o9a a;
    public final long b;

    public jac(o9a o9aVar, long j) {
        this.a = o9aVar;
        this.b = j;
    }

    @Override // o9a
    public final int a() {
        return this.a.a();
    }

    @Override // o9a
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        int b = this.a.b(bb4Var, xd3Var, i);
        if (b == -4) {
            xd3Var.e += this.b;
        }
        return b;
    }

    @Override // o9a
    public final void g() {
        this.a.g();
    }

    @Override // o9a
    public final boolean k() {
        return this.a.k();
    }

    @Override // o9a
    public final int p(long j) {
        return this.a.p(j - this.b);
    }
}
