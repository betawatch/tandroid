// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ew5 implements g9a {
    public final long a;
    public final long b;
    public final int c;
    public final dw5 d;

    public ew5(long j, long j2, long j3) {
        this.d = new dw5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = hwh.a(j3 - j2, j);
    }

    @Override // g9a
    public final long a() {
        return this.b;
    }

    @Override // g9a
    public final long b(long j) {
        dw5 dw5Var = this.d;
        ne neVar = dw5Var.b;
        if (neVar.b == 0) {
            return -9223372036854775807L;
        }
        return neVar.H(lbf.c(dw5Var.a, j));
    }

    @Override // g9a
    public final long c() {
        return this.a;
    }

    @Override // b9a
    public final boolean d() {
        return this.d.d();
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        return this.d.f(j);
    }

    @Override // g9a
    public final int g() {
        return this.c;
    }

    @Override // b9a
    public final long h() {
        return this.d.c;
    }
}
