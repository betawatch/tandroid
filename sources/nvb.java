// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nvb implements rw9 {
    public final rw9 a;
    public final long b;

    public nvb(rw9 rw9Var, long j) {
        this.a = rw9Var;
        this.b = j;
    }

    @Override // rw9
    public final int a() {
        return this.a.a();
    }

    @Override // rw9
    public final void g() {
        this.a.g();
    }

    @Override // rw9
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        int h = this.a.h(ao4Var, ea3Var, i);
        if (h == -4) {
            ea3Var.e += this.b;
        }
        return h;
    }

    @Override // rw9
    public final boolean j() {
        return this.a.j();
    }

    @Override // rw9
    public final int n(long j) {
        return this.a.n(j - this.b);
    }
}
