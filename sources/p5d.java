// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p5d implements w6a {
    public final ew9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public p5d(ew9 ew9Var, int i, long j, long j2) {
        this.a = ew9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ew9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // w6a
    public final boolean c() {
        return true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // w6a
    public final v6a f(long j) {
        ew9 ew9Var = this.a;
        long j2 = this.d - 1;
        long j3 = wkc.j((ew9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = ew9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        y6a y6aVar = new y6a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new v6a(y6aVar, y6aVar);
        }
        long j5 = j3 + 1;
        return new v6a(y6aVar, new y6a(i(j5), (i * j5) + j4));
    }

    @Override // w6a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = wkc.a;
        return wkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
