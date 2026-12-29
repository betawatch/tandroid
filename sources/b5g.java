// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b5g implements g9a {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public b5g(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = hwh.a(j3 - i, j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // g9a
    public final long a() {
        return this.f;
    }

    @Override // g9a
    public final long b(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int f = lbf.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (f * j3) / 100;
        long j5 = jArr[f];
        int i = f + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (f == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // g9a
    public final long c() {
        return this.a + this.b;
    }

    @Override // b9a
    public final boolean d() {
        return this.g != null;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        double d;
        double d2;
        boolean d3 = d();
        int i = this.b;
        long j2 = this.a;
        if (!d3) {
            d9a d9aVar = new d9a(0L, j2 + i);
            return new a9a(d9aVar, d9aVar);
        }
        long k = lbf.k(j, 0L, this.c);
        double d4 = (k * 100.0d) / this.c;
        double d5 = 0.0d;
        if (d4 <= 0.0d) {
            d = 256.0d;
        } else if (d4 >= 100.0d) {
            d = 256.0d;
            d5 = 256.0d;
        } else {
            int i2 = (int) d4;
            long[] jArr = this.g;
            jArr.getClass();
            double d6 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d5 = ((d2 - d6) * (d4 - i2)) + d6;
        }
        long j3 = this.e;
        d9a d9aVar2 = new d9a(k, j2 + lbf.k(Math.round((d5 / d) * j3), i, j3 - 1));
        return new a9a(d9aVar2, d9aVar2);
    }

    @Override // g9a
    public final int g() {
        return this.d;
    }

    @Override // b9a
    public final long h() {
        return this.c;
    }
}
