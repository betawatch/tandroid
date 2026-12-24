// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o4c implements t3a {
    public final t3a a;
    public final long b;

    public o4c(t3a t3aVar, long j) {
        this.a = t3aVar;
        this.b = j;
    }

    @Override // t3a
    public final int a() {
        return this.a.a();
    }

    @Override // t3a
    public final void f() {
        this.a.f();
    }

    @Override // t3a
    public final boolean j() {
        return this.a.j();
    }

    @Override // t3a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // t3a
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        int r = this.a.r(fn4Var, ic3Var, i);
        if (r == -4) {
            ic3Var.e += this.b;
        }
        return r;
    }
}
