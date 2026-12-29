// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n9a extends l9a {
    public final cc7 j;
    public final cc7 k;
    public final long l;

    public n9a(vc9 vc9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, cc7 cc7Var, cc7 cc7Var2, long j7, long j8) {
        super(vc9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = cc7Var;
        this.k = cc7Var2;
        this.l = j4;
    }

    @Override // q9a
    public final q9a a() {
        return new n9a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // q9a
    public final vc9 b(tl9 tl9Var) {
        cc7 cc7Var = this.j;
        if (cc7Var == null) {
            return this.a;
        }
        et4 et4Var = tl9Var.a;
        return new vc9(0L, -1L, cc7Var.s(et4Var.k, 0L, 0L, et4Var.a));
    }

    @Override // l9a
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

    @Override // l9a
    public final vc9 i(rl9 rl9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((o9a) arrayList.get((int) j2)).a : j2 * this.e;
        et4 et4Var = rl9Var.a;
        return new vc9(0L, -1L, this.k.s(et4Var.k, j, j3, et4Var.a));
    }
}
