// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class df3 implements f7a {
    public final /* synthetic */ ef3 a;

    public df3(ef3 ef3Var) {
        this.a = ef3Var;
    }

    @Override // f7a
    public final boolean d() {
        return true;
    }

    @Override // f7a
    public final boolean e() {
        return false;
    }

    @Override // f7a
    public final e7a f(long j) {
        ef3 ef3Var = this.a;
        long j2 = ef3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ef3Var.d.i * j) / 1000000);
        long j3 = ef3Var.c;
        h7a h7aVar = new h7a(j, t7f.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ef3Var.f)).longValue() + j2) - 30000, ef3Var.b, j3 - 1));
        return new e7a(h7aVar, h7aVar);
    }

    @Override // f7a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
