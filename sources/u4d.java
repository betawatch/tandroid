// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u4d implements c6a {
    public final iv9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public u4d(iv9 iv9Var, int i, long j, long j2) {
        this.a = iv9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / iv9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // c6a
    public final b6a f(long j) {
        iv9 iv9Var = this.a;
        long j2 = this.d - 1;
        long j3 = dkc.j((iv9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = iv9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        e6a e6aVar = new e6a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new b6a(e6aVar, e6aVar);
        }
        long j5 = j3 + 1;
        return new b6a(e6aVar, new e6a(i(j5), (i * j5) + j4));
    }

    @Override // c6a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = dkc.a;
        return dkc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
