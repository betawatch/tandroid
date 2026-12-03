// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hv2 extends gv2 implements p4a {
    public final long i;
    public final long j;

    public hv2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // p4a
    public final long a() {
        return this.j;
    }

    @Override // p4a
    public final long b() {
        return this.b;
    }

    @Override // gv2, k4a
    public final j4a e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                m4a m4aVar = new m4a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new j4a(m4aVar, m4aVar);
            }
        }
        return super.e(j);
    }

    @Override // p4a
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // p4a
    public final int g() {
        return this.e;
    }

    @Override // gv2, k4a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
