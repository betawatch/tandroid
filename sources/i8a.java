// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i8a extends g8a {
    public final bn9 j;
    public final bn9 k;
    public final long l;

    public i8a(pb9 pb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, bn9 bn9Var, bn9 bn9Var2, long j7, long j8) {
        super(pb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = bn9Var;
        this.k = bn9Var2;
        this.l = j4;
    }

    @Override // l8a
    public final l8a a() {
        return new i8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // l8a
    public final pb9 b(vk9 vk9Var) {
        bn9 bn9Var = this.j;
        if (bn9Var == null) {
            return this.a;
        }
        hs4 hs4Var = vk9Var.a;
        return new pb9(0L, -1L, bn9Var.j(hs4Var.k, 0L, 0L, hs4Var.a));
    }

    @Override // g8a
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

    @Override // g8a
    public final pb9 i(tk9 tk9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((j8a) arrayList.get((int) j2)).a : j2 * this.e;
        hs4 hs4Var = tk9Var.a;
        return new pb9(0L, -1L, this.k.j(hs4Var.k, j, j3, hs4Var.a));
    }
}
