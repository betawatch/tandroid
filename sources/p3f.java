// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p3f implements aha {
    public final kq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public p3f(kq2 kq2Var, int i, long j, long j2) {
        this.a = kq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / kq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        kq2 kq2Var = this.a;
        long j2 = this.d - 1;
        long k = ghe.k((kq2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = kq2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        cha chaVar = new cha(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new zga(chaVar, chaVar);
        }
        long j4 = k + 1;
        return new zga(chaVar, new cha(i(j4), (i * j4) + j3));
    }

    @Override // aha
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ghe.a;
        return ghe.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
