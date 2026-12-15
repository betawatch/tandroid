// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f8a extends d8a {
    public final ym9 j;
    public final ym9 k;
    public final long l;

    public f8a(mb9 mb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, ym9 ym9Var, ym9 ym9Var2, long j7, long j8) {
        super(mb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = ym9Var;
        this.k = ym9Var2;
        this.l = j4;
    }

    @Override // i8a
    public final i8a a() {
        return new f8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // i8a
    public final mb9 b(sk9 sk9Var) {
        ym9 ym9Var = this.j;
        if (ym9Var == null) {
            return this.a;
        }
        fs4 fs4Var = sk9Var.a;
        return new mb9(0L, -1L, ym9Var.j(fs4Var.k, 0L, 0L, fs4Var.a));
    }

    @Override // d8a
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

    @Override // d8a
    public final mb9 i(qk9 qk9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((g8a) arrayList.get((int) j2)).a : j2 * this.e;
        fs4 fs4Var = qk9Var.a;
        return new mb9(0L, -1L, this.k.j(fs4Var.k, j, j3, fs4Var.a));
    }
}
