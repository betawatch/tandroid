// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pvd implements uaa {
    public final uaa a;
    public final long b;

    public pvd(uaa uaaVar, long j) {
        this.a = uaaVar;
        this.b = j;
    }

    @Override // uaa
    public final int a() {
        return this.a.a();
    }

    @Override // uaa
    public final void b() {
        this.a.b();
    }

    @Override // uaa
    public final boolean j() {
        return this.a.j();
    }

    @Override // uaa
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override // uaa
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        int u = this.a.u(ti4Var, te3Var, i);
        if (u == -4) {
            te3Var.e += this.b;
        }
        return u;
    }
}
