// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class red implements f8a {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public red(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = q5f.a(j3 - i, j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // f8a
    public final long a() {
        return this.f;
    }

    @Override // f8a
    public final long b() {
        return this.a + this.b;
    }

    @Override // f8a
    public final long c(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int f = smc.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (f * j3) / 100;
        long j5 = jArr[f];
        int i = f + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (f == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // a8a
    public final boolean d() {
        return this.g != null;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        double d;
        double d2;
        boolean d3 = d();
        int i = this.b;
        long j2 = this.a;
        if (!d3) {
            c8a c8aVar = new c8a(0L, j2 + i);
            return new z7a(c8aVar, c8aVar);
        }
        long j3 = smc.j(j, 0L, this.c);
        double d4 = (j3 * 100.0d) / this.c;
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
        long j4 = this.e;
        c8a c8aVar2 = new c8a(j3, j2 + smc.j(Math.round((d5 / d) * j4), i, j4 - 1));
        return new z7a(c8aVar2, c8aVar2);
    }

    @Override // f8a
    public final int g() {
        return this.d;
    }

    @Override // a8a
    public final long h() {
        return this.c;
    }
}
