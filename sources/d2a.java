// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d2a extends b2a {
    public final gq9 j;
    public final gq9 k;
    public final long l;

    public d2a(c59 c59Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, gq9 gq9Var, gq9 gq9Var2, long j7, long j8) {
        super(c59Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = gq9Var;
        this.k = gq9Var2;
        this.l = j4;
    }

    @Override // g2a
    public final g2a a() {
        return new d2a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // g2a
    public final c59 b(oe9 oe9Var) {
        gq9 gq9Var = this.j;
        if (gq9Var == null) {
            return this.a;
        }
        np4 np4Var = oe9Var.a;
        return new c59(0L, -1L, gq9Var.g(np4Var.k, 0L, 0L, np4Var.a));
    }

    @Override // b2a
    public final long e(long j) {
        if (this.f != null) {
            return r0.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger multiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = ui0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // b2a
    public final c59 i(me9 me9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((e2a) arrayList.get((int) j2)).a : j2 * this.e;
        np4 np4Var = me9Var.a;
        return new c59(0L, -1L, this.k.g(np4Var.k, j, j3, np4Var.a));
    }
}
