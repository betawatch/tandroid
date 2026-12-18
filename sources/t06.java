// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t06 implements xfa {
    public final long a;
    public final long b;
    public final int c;
    public final s06 d;

    public t06(long j, long j2, long j3) {
        this.d = new s06(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = dgf.a(j3 - j2, j);
    }

    @Override // xfa
    public final long a() {
        return this.b;
    }

    @Override // xfa
    public final long b() {
        return this.a;
    }

    @Override // sfa
    public final boolean c() {
        return this.d.c();
    }

    @Override // xfa
    public final long d(long j) {
        s06 s06Var = this.d;
        rd rdVar = s06Var.b;
        if (rdVar.b == 0) {
            return -9223372036854775807L;
        }
        return rdVar.n0(ovc.c(s06Var.a, j));
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        return this.d.f(j);
    }

    @Override // xfa
    public final int g() {
        return this.c;
    }

    @Override // sfa
    public final long h() {
        return this.d.c;
    }
}
