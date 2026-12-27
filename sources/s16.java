// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s16 implements fha {
    public final long a;
    public final long b;
    public final int c;
    public final r16 d;

    public s16(long j, long j2, long j3) {
        this.d = new r16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = y1h.a(j3 - j2, j);
    }

    @Override // fha
    public final long a() {
        return this.b;
    }

    @Override // fha
    public final long b() {
        return this.a;
    }

    @Override // aha
    public final boolean c() {
        return this.d.c();
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        return this.d.e(j);
    }

    @Override // fha
    public final long f(long j) {
        r16 r16Var = this.d;
        re reVar = r16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(ghe.c(r16Var.a, j));
    }

    @Override // fha
    public final int g() {
        return this.c;
    }

    @Override // aha
    public final long h() {
        return this.d.c;
    }
}
