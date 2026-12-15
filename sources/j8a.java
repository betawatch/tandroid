// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j8a extends h8a {
    public final cn9 j;
    public final cn9 k;
    public final long l;

    public j8a(qb9 qb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, cn9 cn9Var, cn9 cn9Var2, long j7, long j8) {
        super(qb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = cn9Var;
        this.k = cn9Var2;
        this.l = j4;
    }

    @Override // m8a
    public final m8a a() {
        return new j8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // m8a
    public final qb9 b(wk9 wk9Var) {
        cn9 cn9Var = this.j;
        if (cn9Var == null) {
            return this.a;
        }
        is4 is4Var = wk9Var.a;
        return new qb9(0L, -1L, cn9Var.j(is4Var.k, 0L, 0L, is4Var.a));
    }

    @Override // h8a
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
        int i = dj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // h8a
    public final qb9 i(uk9 uk9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((k8a) arrayList.get((int) j2)).a : j2 * this.e;
        is4 is4Var = uk9Var.a;
        return new qb9(0L, -1L, this.k.j(is4Var.k, j, j3, is4Var.a));
    }
}
