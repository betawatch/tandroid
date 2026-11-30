// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c3a extends a3a {
    public final er9 j;
    public final er9 k;
    public final long l;

    public c3a(b69 b69Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, er9 er9Var, er9 er9Var2, long j7, long j8) {
        super(b69Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = er9Var;
        this.k = er9Var2;
        this.l = j4;
    }

    @Override // f3a
    public final f3a a() {
        return new c3a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // f3a
    public final b69 b(lf9 lf9Var) {
        er9 er9Var = this.j;
        if (er9Var == null) {
            return this.a;
        }
        np4 np4Var = lf9Var.a;
        return new b69(0L, -1L, er9Var.g(np4Var.k, 0L, 0L, np4Var.a));
    }

    @Override // a3a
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

    @Override // a3a
    public final b69 i(jf9 jf9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((d3a) arrayList.get((int) j2)).a : j2 * this.e;
        np4 np4Var = jf9Var.a;
        return new b69(0L, -1L, this.k.g(np4Var.k, j, j3, np4Var.a));
    }
}
