// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ezc implements k1a {
    public final qq9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ezc(qq9 qq9Var, int i, long j, long j2) {
        this.a = qq9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qq9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // k1a
    public final boolean c() {
        return true;
    }

    @Override // k1a
    public final boolean d() {
        return false;
    }

    @Override // k1a
    public final j1a e(long j) {
        qq9 qq9Var = this.a;
        long j2 = this.d - 1;
        long j3 = xec.j((qq9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = qq9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        m1a m1aVar = new m1a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new j1a(m1aVar, m1aVar);
        }
        long j5 = j3 + 1;
        return new j1a(m1aVar, new m1a(i(j5), (i * j5) + j4));
    }

    @Override // k1a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = xec.a;
        return xec.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
