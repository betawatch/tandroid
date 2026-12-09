// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qv2 extends pv2 implements b7a {
    public final long i;
    public final long j;

    public qv2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // b7a
    public final long a() {
        return this.j;
    }

    @Override // b7a
    public final long b() {
        return this.b;
    }

    @Override // b7a
    public final long e(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // pv2, w6a
    public final v6a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                y6a y6aVar = new y6a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new v6a(y6aVar, y6aVar);
            }
        }
        return super.f(j);
    }

    @Override // b7a
    public final int g() {
        return this.e;
    }

    @Override // pv2, w6a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
