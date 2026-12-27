// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q16 implements gga {
    public final long a;
    public final long b;
    public final int c;
    public final p16 d;

    public q16(long j, long j2, long j3) {
        this.d = new p16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = k0h.a(j3 - j2, j);
    }

    @Override // gga
    public final long a() {
        return this.b;
    }

    @Override // gga
    public final long b() {
        return this.a;
    }

    @Override // bga
    public final boolean c() {
        return this.d.c();
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        return this.d.e(j);
    }

    @Override // gga
    public final long f(long j) {
        p16 p16Var = this.d;
        re reVar = p16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(ufe.c(p16Var.a, j));
    }

    @Override // gga
    public final int g() {
        return this.c;
    }

    @Override // bga
    public final long h() {
        return this.d.c;
    }
}
