// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k7d implements y7a {
    public final fx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public k7d(fx9 fx9Var, int i, long j, long j2) {
        this.a = fx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / fx9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        fx9 fx9Var = this.a;
        long j2 = this.d - 1;
        long j3 = pmc.j((fx9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = fx9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        a8a a8aVar = new a8a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new x7a(a8aVar, a8aVar);
        }
        long j5 = j3 + 1;
        return new x7a(a8aVar, new a8a(i(j5), (i * j5) + j4));
    }

    @Override // y7a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = pmc.a;
        return pmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
