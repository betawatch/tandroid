// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fx2 extends ex2 implements xfa {
    public final long i;
    public final long j;

    public fx2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // xfa
    public final long a() {
        return this.j;
    }

    @Override // xfa
    public final long b() {
        return this.b;
    }

    @Override // xfa
    public final long d(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // ex2, sfa
    public final rfa f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                ufa ufaVar = new ufa(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new rfa(ufaVar, ufaVar);
            }
        }
        return super.f(j);
    }

    @Override // xfa
    public final int g() {
        return this.e;
    }

    @Override // ex2, sfa
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
