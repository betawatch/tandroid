// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aw2 extends zv2 implements z7a {
    public final long i;
    public final long j;

    public aw2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // z7a
    public final long a() {
        return this.j;
    }

    @Override // z7a
    public final long b() {
        return this.b;
    }

    @Override // z7a
    public final long c(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // zv2, u7a
    public final t7a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                w7a w7aVar = new w7a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new t7a(w7aVar, w7aVar);
            }
        }
        return super.f(j);
    }

    @Override // z7a
    public final int g() {
        return this.e;
    }

    @Override // zv2, u7a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
