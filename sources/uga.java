// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uga extends sga {
    public final xg8 j;
    public final xg8 k;
    public final long l;

    public uga(ij9 ij9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, xg8 xg8Var, xg8 xg8Var2, long j7, long j8) {
        super(ij9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = xg8Var;
        this.k = xg8Var2;
        this.l = j4;
    }

    @Override // xga
    public final xga a() {
        return new uga(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // xga
    public final ij9 b(ns9 ns9Var) {
        xg8 xg8Var = this.j;
        if (xg8Var == null) {
            return this.a;
        }
        gx4 gx4Var = ns9Var.a;
        return new ij9(0L, -1L, xg8Var.u(gx4Var.k, 0L, 0L, gx4Var.a));
    }

    @Override // sga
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
        int i = pk0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // sga
    public final ij9 i(ls9 ls9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((vga) arrayList.get((int) j2)).a : j2 * this.e;
        gx4 gx4Var = ls9Var.a;
        return new ij9(0L, -1L, this.k.u(gx4Var.k, j, j3, gx4Var.a));
    }
}
