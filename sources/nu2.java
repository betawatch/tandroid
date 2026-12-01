// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nu2 extends mu2 implements y3a {
    public final long i;
    public final long j;

    public nu2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // y3a
    public final long a() {
        return this.j;
    }

    @Override // y3a
    public final long b() {
        return this.b;
    }

    @Override // mu2, t3a
    public final s3a e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                v3a v3aVar = new v3a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new s3a(v3aVar, v3aVar);
            }
        }
        return super.e(j);
    }

    @Override // y3a
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // y3a
    public final int g() {
        return this.e;
    }

    @Override // mu2, t3a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
