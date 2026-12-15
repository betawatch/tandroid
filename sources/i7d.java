// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i7d implements x7a {
    public final ex9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public i7d(ex9 ex9Var, int i, long j, long j2) {
        this.a = ex9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ex9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // x7a
    public final boolean d() {
        return true;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        ex9 ex9Var = this.a;
        long j2 = this.d - 1;
        long j3 = nmc.j((ex9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = ex9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        z7a z7aVar = new z7a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new w7a(z7aVar, z7aVar);
        }
        long j5 = j3 + 1;
        return new w7a(z7aVar, new z7a(i(j5), (i * j5) + j4));
    }

    @Override // x7a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = nmc.a;
        return nmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
