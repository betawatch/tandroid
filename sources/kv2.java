// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kv2 extends jv2 implements h6a {
    public final long i;
    public final long j;

    public kv2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // h6a
    public final long a() {
        return this.j;
    }

    @Override // h6a
    public final long b() {
        return this.b;
    }

    @Override // h6a
    public final long e(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // jv2, c6a
    public final b6a f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                e6a e6aVar = new e6a(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new b6a(e6aVar, e6aVar);
            }
        }
        return super.f(j);
    }

    @Override // h6a
    public final int g() {
        return this.e;
    }

    @Override // jv2, c6a
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
