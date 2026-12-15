// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aw2 extends zv2 implements c8a {
    public final long i;
    public final long j;

    public aw2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // c8a
    public final long a() {
        return this.j;
    }

    @Override // c8a
    public final long b() {
        return this.b;
    }

    @Override // c8a
    public final long c(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // zv2, x7a
    public final w7a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                z7a z7aVar = new z7a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new w7a(z7aVar, z7aVar);
            }
        }
        return super.f(j);
    }

    @Override // c8a
    public final int g() {
        return this.e;
    }

    @Override // zv2, x7a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
