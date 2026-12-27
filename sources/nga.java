// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nga extends lga {
    public final sg8 j;
    public final sg8 k;
    public final long l;

    public nga(dj9 dj9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, sg8 sg8Var, sg8 sg8Var2, long j7, long j8) {
        super(dj9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = sg8Var;
        this.k = sg8Var2;
        this.l = j4;
    }

    @Override // qga
    public final qga a() {
        return new nga(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // qga
    public final dj9 b(hs9 hs9Var) {
        sg8 sg8Var = this.j;
        if (sg8Var == null) {
            return this.a;
        }
        bx4 bx4Var = hs9Var.a;
        return new dj9(0L, -1L, sg8Var.t(bx4Var.k, 0L, 0L, bx4Var.a));
    }

    @Override // lga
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
        int i = mk0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // lga
    public final dj9 i(fs9 fs9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((oga) arrayList.get((int) j2)).a : j2 * this.e;
        bx4 bx4Var = fs9Var.a;
        return new dj9(0L, -1L, this.k.t(bx4Var.k, j, j3, bx4Var.a));
    }
}
