// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tad implements v9a {
    public final cz9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public tad(cz9 cz9Var, int i, long j, long j2) {
        this.a = cz9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / cz9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        cz9 cz9Var = this.a;
        long j2 = this.d - 1;
        long j3 = spc.j((cz9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = cz9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        x9a x9aVar = new x9a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new u9a(x9aVar, x9aVar);
        }
        long j5 = j3 + 1;
        return new u9a(x9aVar, new x9a(i(j5), (i * j5) + j4));
    }

    @Override // v9a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = spc.a;
        return spc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
