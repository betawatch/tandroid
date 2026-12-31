// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m3a extends k3a {
    public final c27 j;
    public final c27 k;
    public final long l;

    public m3a(n79 n79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, c27 c27Var, c27 c27Var2, long j7, long j8) {
        super(n79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = c27Var;
        this.k = c27Var2;
        this.l = j4;
    }

    @Override // p3a
    public final p3a a() {
        return new m3a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // p3a
    public final n79 b(ig9 ig9Var) {
        c27 c27Var = this.j;
        if (c27Var == null) {
            return this.a;
        }
        qq4 qq4Var = ig9Var.a;
        return new n79(0L, -1L, c27Var.x(qq4Var.k, 0L, 0L, qq4Var.a));
    }

    @Override // k3a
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
        int i = nj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // k3a
    public final n79 i(gg9 gg9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((n3a) arrayList.get((int) j2)).a : j2 * this.e;
        qq4 qq4Var = gg9Var.a;
        return new n79(0L, -1L, this.k.x(qq4Var.k, j, j3, qq4Var.a));
    }
}
