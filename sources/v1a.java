// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v1a extends t1a {
    public final uq9 j;
    public final uq9 k;
    public final long l;

    public v1a(v49 v49Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, uq9 uq9Var, uq9 uq9Var2, long j7, long j8) {
        super(v49Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = uq9Var;
        this.k = uq9Var2;
        this.l = j4;
    }

    @Override // y1a
    public final y1a a() {
        return new v1a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // y1a
    public final v49 b(ee9 ee9Var) {
        uq9 uq9Var = this.j;
        if (uq9Var == null) {
            return this.a;
        }
        ip4 ip4Var = ee9Var.a;
        return new v49(0L, -1L, uq9Var.g(ip4Var.k, 0L, 0L, ip4Var.a));
    }

    @Override // t1a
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
        int i = uh0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // t1a
    public final v49 i(ce9 ce9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((w1a) arrayList.get((int) j2)).a : j2 * this.e;
        ip4 ip4Var = ce9Var.a;
        return new v49(0L, -1L, this.k.g(ip4Var.k, j, j3, ip4Var.a));
    }
}
