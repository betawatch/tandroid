// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class f4a extends d4a {
    public final is9 j;
    public final is9 k;
    public final long l;

    public f4a(f79 f79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, is9 is9Var, is9 is9Var2, long j7, long j8) {
        super(f79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = is9Var;
        this.k = is9Var2;
        this.l = j4;
    }

    @Override // i4a
    public final i4a a() {
        return new f4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // i4a
    public final f79 b(pg9 pg9Var) {
        is9 is9Var = this.j;
        if (is9Var == null) {
            return this.a;
        }
        jq4 jq4Var = pg9Var.a;
        return new f79(0L, -1L, is9Var.f(jq4Var.k, 0L, 0L, jq4Var.a));
    }

    @Override // d4a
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
        int i = ei0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // d4a
    public final f79 i(ng9 ng9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((g4a) arrayList.get((int) j2)).a : j2 * this.e;
        jq4 jq4Var = ng9Var.a;
        return new f79(0L, -1L, this.k.f(jq4Var.k, j, j3, jq4Var.a));
    }
}
