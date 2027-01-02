// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ncg implements vy9 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public ncg(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = r4i.a(j3 - i, j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // vy9
    public final long a() {
        return this.f;
    }

    @Override // vy9
    public final long b() {
        return this.a + this.b;
    }

    @Override // vy9
    public final long c(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int f = ojf.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (f * j3) / 100;
        long j5 = jArr[f];
        int i = f + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (f == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // qy9
    public final boolean d() {
        return this.g != null;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        double d;
        double d2;
        boolean d3 = d();
        int i = this.b;
        long j2 = this.a;
        if (!d3) {
            sy9 sy9Var = new sy9(0L, j2 + i);
            return new py9(sy9Var, sy9Var);
        }
        long k = ojf.k(j, 0L, this.c);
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
        sy9 sy9Var2 = new sy9(k, j2 + ojf.k(Math.round((d5 / d) * j3), i, j3 - 1));
        return new py9(sy9Var2, sy9Var2);
    }

    @Override // vy9
    public final int g() {
        return this.d;
    }

    @Override // qy9
    public final long h() {
        return this.c;
    }
}
