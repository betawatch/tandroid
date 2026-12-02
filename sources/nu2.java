// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nu2 extends mu2 implements z3a {
    public final long i;
    public final long j;

    public nu2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // z3a
    public final long a() {
        return this.j;
    }

    @Override // z3a
    public final long b() {
        return this.b;
    }

    @Override // mu2, u3a
    public final t3a e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                w3a w3aVar = new w3a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new t3a(w3aVar, w3aVar);
            }
        }
        return super.e(j);
    }

    @Override // z3a
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // z3a
    public final int g() {
        return this.e;
    }

    @Override // mu2, u3a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
