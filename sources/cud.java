// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cud implements v9a {
    public final v9a a;
    public final long b;

    public cud(v9a v9aVar, long j) {
        this.a = v9aVar;
        this.b = j;
    }

    @Override // v9a
    public final int a() {
        return this.a.a();
    }

    @Override // v9a
    public final void b() {
        this.a.b();
    }

    @Override // v9a
    public final boolean j() {
        return this.a.j();
    }

    @Override // v9a
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        int u = this.a.u(si4Var, se3Var, i);
        if (u == -4) {
            se3Var.e += this.b;
        }
        return u;
    }
}
