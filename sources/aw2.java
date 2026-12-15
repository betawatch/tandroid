// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class aw2 extends zv2 implements f8a {
    public final long i;
    public final long j;

    public aw2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // f8a
    public final long a() {
        return this.j;
    }

    @Override // f8a
    public final long b() {
        return this.b;
    }

    @Override // f8a
    public final long c(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // zv2, a8a
    public final z7a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                c8a c8aVar = new c8a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new z7a(c8aVar, c8aVar);
            }
        }
        return super.f(j);
    }

    @Override // f8a
    public final int g() {
        return this.e;
    }

    @Override // zv2, a8a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
