// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s7a extends q7a {
    public final wa7 j;
    public final wa7 k;
    public final long l;

    public s7a(cb9 cb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, wa7 wa7Var, wa7 wa7Var2, long j7, long j8) {
        super(cb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = wa7Var;
        this.k = wa7Var2;
        this.l = j4;
    }

    @Override // v7a
    public final v7a a() {
        return new s7a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // v7a
    public final cb9 b(bk9 bk9Var) {
        wa7 wa7Var = this.j;
        if (wa7Var == null) {
            return this.a;
        }
        dt4 dt4Var = bk9Var.a;
        return new cb9(0L, -1L, wa7Var.t(dt4Var.k, 0L, 0L, dt4Var.a));
    }

    @Override // q7a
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
        int i = tj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // q7a
    public final cb9 i(zj9 zj9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((t7a) arrayList.get((int) j2)).a : j2 * this.e;
        dt4 dt4Var = zj9Var.a;
        return new cb9(0L, -1L, this.k.t(dt4Var.k, j, j3, dt4Var.a));
    }
}
