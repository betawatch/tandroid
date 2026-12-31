// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o5g implements a3a {
    public final im2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public o5g(im2 im2Var, int i, long j, long j2) {
        this.a = im2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / im2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        im2 im2Var = this.a;
        long j2 = this.d - 1;
        long k = pjf.k((im2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = im2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        c3a c3aVar = new c3a(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new z2a(c3aVar, c3aVar);
        }
        long j4 = k + 1;
        return new z2a(c3aVar, new c3a(i(j4), (i * j4) + j3));
    }

    @Override // a3a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = pjf.a;
        return pjf.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
