// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gaa extends eaa {
    public final on9 j;
    public final on9 k;
    public final long l;

    public gaa(od9 od9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, on9 on9Var, on9 on9Var2, long j7, long j8) {
        super(od9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = on9Var;
        this.k = on9Var2;
        this.l = j4;
    }

    @Override // jaa
    public final jaa a() {
        return new gaa(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // jaa
    public final od9 b(tm9 tm9Var) {
        on9 on9Var = this.j;
        if (on9Var == null) {
            return this.a;
        }
        is4 is4Var = tm9Var.a;
        return new od9(0L, -1L, on9Var.h(is4Var.k, 0L, 0L, is4Var.a));
    }

    @Override // eaa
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

    @Override // eaa
    public final od9 i(rm9 rm9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((haa) arrayList.get((int) j2)).a : j2 * this.e;
        is4 is4Var = rm9Var.a;
        return new od9(0L, -1L, this.k.h(is4Var.k, j, j3, is4Var.a));
    }
}
