// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e4a extends c4a {
    public final gs9 j;
    public final gs9 k;
    public final long l;

    public e4a(d79 d79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, gs9 gs9Var, gs9 gs9Var2, long j7, long j8) {
        super(d79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = gs9Var;
        this.k = gs9Var2;
        this.l = j4;
    }

    @Override // h4a
    public final h4a a() {
        return new e4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // h4a
    public final d79 b(pg9 pg9Var) {
        gs9 gs9Var = this.j;
        if (gs9Var == null) {
            return this.a;
        }
        kq4 kq4Var = pg9Var.a;
        return new d79(0L, -1L, gs9Var.f(kq4Var.k, 0L, 0L, kq4Var.a));
    }

    @Override // c4a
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

    @Override // c4a
    public final d79 i(ng9 ng9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((f4a) arrayList.get((int) j2)).a : j2 * this.e;
        kq4 kq4Var = ng9Var.a;
        return new d79(0L, -1L, this.k.f(kq4Var.k, j, j3, kq4Var.a));
    }
}
