// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ega extends cga {
    public final e29 j;
    public final e29 k;
    public final long l;

    public ega(oi9 oi9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, e29 e29Var, e29 e29Var2, long j7, long j8) {
        super(oi9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = e29Var;
        this.k = e29Var2;
        this.l = j4;
    }

    @Override // hga
    public final hga a() {
        return new ega(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // hga
    public final oi9 b(vr9 vr9Var) {
        e29 e29Var = this.j;
        if (e29Var == null) {
            return this.a;
        }
        ew4 ew4Var = vr9Var.a;
        return new oi9(0L, -1L, e29Var.A(ew4Var.k, 0L, 0L, ew4Var.a));
    }

    @Override // cga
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
        int i = pj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // cga
    public final oi9 i(tr9 tr9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((fga) arrayList.get((int) j2)).a : j2 * this.e;
        ew4 ew4Var = tr9Var.a;
        return new oi9(0L, -1L, this.k.A(ew4Var.k, j, j3, ew4Var.a));
    }
}
