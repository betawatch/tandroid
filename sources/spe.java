// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class spe implements y2a {
    public final y2a a;
    public final long b;

    public spe(y2a y2aVar, long j) {
        this.a = y2aVar;
        this.b = j;
    }

    @Override // y2a
    public final int a() {
        return this.a.a();
    }

    @Override // y2a
    public final boolean d() {
        return this.a.d();
    }

    @Override // y2a
    public final void e() {
        this.a.e();
    }

    @Override // y2a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // y2a
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        int p = this.a.p(ey3Var, xb3Var, i);
        if (p == -4) {
            xb3Var.e += this.b;
        }
        return p;
    }
}
