// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aw2 extends zv2 implements d8a {
    public final long i;
    public final long j;

    public aw2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // d8a
    public final long a() {
        return this.j;
    }

    @Override // d8a
    public final long b() {
        return this.b;
    }

    @Override // d8a
    public final long c(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // zv2, y7a
    public final x7a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                a8a a8aVar = new a8a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new x7a(a8aVar, a8aVar);
            }
        }
        return super.f(j);
    }

    @Override // d8a
    public final int g() {
        return this.e;
    }

    @Override // zv2, y7a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
