// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m7d implements a8a {
    public final hx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public m7d(hx9 hx9Var, int i, long j, long j2) {
        this.a = hx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / hx9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        hx9 hx9Var = this.a;
        long j2 = this.d - 1;
        long j3 = smc.j((hx9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = hx9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        c8a c8aVar = new c8a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new z7a(c8aVar, c8aVar);
        }
        long j5 = j3 + 1;
        return new z7a(c8aVar, new c8a(i(j5), (i * j5) + j4));
    }

    @Override // a8a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = smc.a;
        return smc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
