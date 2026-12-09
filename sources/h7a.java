// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h7a extends f7a {
    public final kv9 j;
    public final kv9 k;
    public final long l;

    public h7a(ua9 ua9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, kv9 kv9Var, kv9 kv9Var2, long j7, long j8) {
        super(ua9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = kv9Var;
        this.k = kv9Var2;
        this.l = j4;
    }

    @Override // k7a
    public final k7a a() {
        return new h7a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // k7a
    public final ua9 b(ak9 ak9Var) {
        kv9 kv9Var = this.j;
        if (kv9Var == null) {
            return this.a;
        }
        ur4 ur4Var = ak9Var.a;
        return new ua9(0L, -1L, kv9Var.f(ur4Var.k, 0L, 0L, ur4Var.a));
    }

    @Override // f7a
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
        int i = cj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // f7a
    public final ua9 i(yj9 yj9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((i7a) arrayList.get((int) j2)).a : j2 * this.e;
        ur4 ur4Var = yj9Var.a;
        return new ua9(0L, -1L, this.k.f(ur4Var.k, j, j3, ur4Var.a));
    }
}
