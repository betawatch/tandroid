// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b2c implements a2a {
    public final a2a a;
    public final long b;

    public b2c(a2a a2aVar, long j) {
        this.a = a2aVar;
        this.b = j;
    }

    @Override // a2a
    public final int a() {
        return this.a.a();
    }

    @Override // a2a
    public final void b() {
        this.a.b();
    }

    @Override // a2a
    public final boolean j() {
        return this.a.j();
    }

    @Override // a2a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // a2a
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(rq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
