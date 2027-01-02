// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ic3 implements qy9 {
    public final /* synthetic */ jc3 a;

    public ic3(jc3 jc3Var) {
        this.a = jc3Var;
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
        jc3 jc3Var = this.a;
        long j2 = jc3Var.b;
        BigInteger valueOf = BigInteger.valueOf((jc3Var.d.i * j) / 1000000);
        long j3 = jc3Var.c;
        sy9 sy9Var = new sy9(j, ojf.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(jc3Var.f)).longValue() + j2) - 30000, jc3Var.b, j3 - 1));
        return new py9(sy9Var, sy9Var);
    }

    @Override // qy9
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
