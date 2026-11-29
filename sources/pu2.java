// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pu2 extends ou2 implements x1a {
    public final long i;
    public final long j;

    public pu2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // x1a
    public final long a() {
        return this.j;
    }

    @Override // x1a
    public final long b() {
        return this.b;
    }

    @Override // ou2, s1a
    public final r1a e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                u1a u1aVar = new u1a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new r1a(u1aVar, u1aVar);
            }
        }
        return super.e(j);
    }

    @Override // x1a
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // x1a
    public final int g() {
        return this.e;
    }

    @Override // ou2, s1a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
