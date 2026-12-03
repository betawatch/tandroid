// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u4a extends s4a {
    public final xs9 j;
    public final xs9 k;
    public final long l;

    public u4a(w79 w79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, xs9 xs9Var, xs9 xs9Var2, long j7, long j8) {
        super(w79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = xs9Var;
        this.k = xs9Var2;
        this.l = j4;
    }

    @Override // x4a
    public final x4a a() {
        return new u4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // x4a
    public final w79 b(eh9 eh9Var) {
        xs9 xs9Var = this.j;
        if (xs9Var == null) {
            return this.a;
        }
        cr4 cr4Var = eh9Var.a;
        return new w79(0L, -1L, xs9Var.j(cr4Var.k, 0L, 0L, cr4Var.a));
    }

    @Override // s4a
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
        int i = ri0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // s4a
    public final w79 i(ch9 ch9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((v4a) arrayList.get((int) j2)).a : j2 * this.e;
        cr4 cr4Var = ch9Var.a;
        return new w79(0L, -1L, this.k.j(cr4Var.k, j, j3, cr4Var.a));
    }
}
