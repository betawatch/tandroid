// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d6a extends b6a {
    public final du9 j;
    public final du9 k;
    public final long l;

    public d6a(g99 g99Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, du9 du9Var, du9 du9Var2, long j7, long j8) {
        super(g99Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = du9Var;
        this.k = du9Var2;
        this.l = j4;
    }

    @Override // g6a
    public final g6a a() {
        return new d6a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // g6a
    public final g99 b(li9 li9Var) {
        du9 du9Var = this.j;
        if (du9Var == null) {
            return this.a;
        }
        mr4 mr4Var = li9Var.a;
        return new g99(0L, -1L, du9Var.f(mr4Var.k, 0L, 0L, mr4Var.a));
    }

    @Override // b6a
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
        int i = si0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // b6a
    public final g99 i(ji9 ji9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((e6a) arrayList.get((int) j2)).a : j2 * this.e;
        mr4 mr4Var = ji9Var.a;
        return new g99(0L, -1L, this.k.f(mr4Var.k, j, j3, mr4Var.a));
    }
}
