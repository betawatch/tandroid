// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ay2 extends zx2 implements fha {
    public final long i;
    public final long j;

    public ay2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // fha
    public final long a() {
        return this.j;
    }

    @Override // fha
    public final long b() {
        return this.b;
    }

    @Override // zx2, aha
    public final zga e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                cha chaVar = new cha(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new zga(chaVar, chaVar);
            }
        }
        return super.e(j);
    }

    @Override // fha
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // fha
    public final int g() {
        return this.e;
    }

    @Override // zx2, aha
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
