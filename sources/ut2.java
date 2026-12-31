// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ut2 extends tt2 implements f3a {
    public final long i;
    public final long j;

    public ut2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // f3a
    public final long a(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // f3a
    public final long b() {
        return this.j;
    }

    @Override // f3a
    public final long c() {
        return this.b;
    }

    @Override // tt2, a3a
    public final z2a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                c3a c3aVar = new c3a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new z2a(c3aVar, c3aVar);
            }
        }
        return super.f(j);
    }

    @Override // f3a
    public final int g() {
        return this.e;
    }

    @Override // tt2, a3a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
