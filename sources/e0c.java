// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e0c implements x0a {
    public final x0a a;
    public final long b;

    public e0c(x0a x0aVar, long j) {
        this.a = x0aVar;
        this.b = j;
    }

    @Override // x0a
    public final int a() {
        return this.a.a();
    }

    @Override // x0a
    public final void f() {
        this.a.f();
    }

    @Override // x0a
    public final boolean j() {
        return this.a.j();
    }

    @Override // x0a
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override // x0a
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        int o = this.a.o(dq4Var, bc3Var, i);
        if (o == -4) {
            bc3Var.e += this.b;
        }
        return o;
    }
}
