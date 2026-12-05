// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gv2 extends fv2 implements x5a {
    public final long i;
    public final long j;

    public gv2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // x5a
    public final long a() {
        return this.j;
    }

    @Override // x5a
    public final long b() {
        return this.b;
    }

    @Override // fv2, s5a
    public final r5a e(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                u5a u5aVar = new u5a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new r5a(u5aVar, u5aVar);
            }
        }
        return super.e(j);
    }

    @Override // x5a
    public final long f(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // x5a
    public final int g() {
        return this.e;
    }

    @Override // fv2, s5a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
