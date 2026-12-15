// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l8a extends j8a {
    public final en9 j;
    public final en9 k;
    public final long l;

    public l8a(sb9 sb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, en9 en9Var, en9 en9Var2, long j7, long j8) {
        super(sb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = en9Var;
        this.k = en9Var2;
        this.l = j4;
    }

    @Override // o8a
    public final o8a a() {
        return new l8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // o8a
    public final sb9 b(yk9 yk9Var) {
        en9 en9Var = this.j;
        if (en9Var == null) {
            return this.a;
        }
        is4 is4Var = yk9Var.a;
        return new sb9(0L, -1L, en9Var.j(is4Var.k, 0L, 0L, is4Var.a));
    }

    @Override // j8a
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

    @Override // j8a
    public final sb9 i(wk9 wk9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((m8a) arrayList.get((int) j2)).a : j2 * this.e;
        is4 is4Var = wk9Var.a;
        return new sb9(0L, -1L, this.k.j(is4Var.k, j, j3, is4Var.a));
    }
}
