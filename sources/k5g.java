// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k5g implements qy9 {
    public final ml2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public k5g(ml2 ml2Var, int i, long j, long j2) {
        this.a = ml2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ml2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // qy9
    public final boolean d() {
        return true;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        ml2 ml2Var = this.a;
        long j2 = this.d - 1;
        long k = ojf.k((ml2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = ml2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        sy9 sy9Var = new sy9(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new py9(sy9Var, sy9Var);
        }
        long j4 = k + 1;
        return new py9(sy9Var, new sy9(i(j4), (i * j4) + j3));
    }

    @Override // qy9
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ojf.a;
        return ojf.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
