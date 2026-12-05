// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dzb implements rz9 {
    public final rz9 a;
    public final long b;

    public dzb(rz9 rz9Var, long j) {
        this.a = rz9Var;
        this.b = j;
    }

    @Override // rz9
    public final int a() {
        return this.a.a();
    }

    @Override // rz9
    public final void g() {
        this.a.g();
    }

    @Override // rz9
    public final boolean i() {
        return this.a.i();
    }

    @Override // rz9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // rz9
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        int p = this.a.p(nm4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
