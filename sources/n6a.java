// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n6a extends l6a {
    public final ou9 j;
    public final ou9 k;
    public final long l;

    public n6a(p99 p99Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, ou9 ou9Var, ou9 ou9Var2, long j7, long j8) {
        super(p99Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = ou9Var;
        this.k = ou9Var2;
        this.l = j4;
    }

    @Override // q6a
    public final q6a a() {
        return new n6a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // q6a
    public final p99 b(wi9 wi9Var) {
        ou9 ou9Var = this.j;
        if (ou9Var == null) {
            return this.a;
        }
        or4 or4Var = wi9Var.a;
        return new p99(0L, -1L, ou9Var.j(or4Var.k, 0L, 0L, or4Var.a));
    }

    @Override // l6a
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
        int i = xi0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // l6a
    public final p99 i(ui9 ui9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((o6a) arrayList.get((int) j2)).a : j2 * this.e;
        or4 or4Var = ui9Var.a;
        return new p99(0L, -1L, this.k.j(or4Var.k, j, j3, or4Var.a));
    }
}
