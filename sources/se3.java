// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class se3 implements q6a {
    public final /* synthetic */ te3 a;

    public se3(te3 te3Var) {
        this.a = te3Var;
    }

    @Override // q6a
    public final boolean c() {
        return true;
    }

    @Override // q6a
    public final boolean d() {
        return false;
    }

    @Override // q6a
    public final p6a f(long j) {
        te3 te3Var = this.a;
        long j2 = te3Var.b;
        BigInteger valueOf = BigInteger.valueOf((te3Var.d.i * j) / 1000000);
        long j3 = te3Var.c;
        s6a s6aVar = new s6a(j, nkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(te3Var.f)).longValue() + j2) - 30000, te3Var.b, j3 - 1));
        return new p6a(s6aVar, s6aVar);
    }

    @Override // q6a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
