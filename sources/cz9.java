// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cz9 extends az9 {
    public final lu6 j;
    public final lu6 k;
    public final long l;

    public cz9(z39 z39Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, lu6 lu6Var, lu6 lu6Var2, long j7, long j8) {
        super(z39Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = lu6Var;
        this.k = lu6Var2;
        this.l = j4;
    }

    @Override // fz9
    public final fz9 a() {
        return new cz9(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // fz9
    public final z39 b(pc9 pc9Var) {
        lu6 lu6Var = this.j;
        if (lu6Var == null) {
            return this.a;
        }
        wo4 wo4Var = pc9Var.a;
        return new z39(0L, -1L, lu6Var.y0(wo4Var.k, 0L, 0L, wo4Var.a));
    }

    @Override // az9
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
        int i = mj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // az9
    public final z39 i(nc9 nc9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((dz9) arrayList.get((int) j2)).a : j2 * this.e;
        wo4 wo4Var = nc9Var.a;
        return new z39(0L, -1L, this.k.y0(wo4Var.k, j, j3, wo4Var.a));
    }
}
