// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rme implements f1a {
    public final f1a a;
    public final long b;

    public rme(f1a f1aVar, long j) {
        this.a = f1aVar;
        this.b = j;
    }

    @Override // f1a
    public final int a() {
        return this.a.a();
    }

    @Override // f1a
    public final boolean d() {
        return this.a.d();
    }

    @Override // f1a
    public final void e() {
        this.a.e();
    }

    @Override // f1a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // f1a
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        int p = this.a.p(dy3Var, wb3Var, i);
        if (p == -4) {
            wb3Var.e += this.b;
        }
        return p;
    }
}
