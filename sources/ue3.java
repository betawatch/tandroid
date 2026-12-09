// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ue3 implements w6a {
    public final /* synthetic */ ve3 a;

    public ue3(ve3 ve3Var) {
        this.a = ve3Var;
    }

    @Override // w6a
    public final boolean c() {
        return true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // w6a
    public final v6a f(long j) {
        ve3 ve3Var = this.a;
        long j2 = ve3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ve3Var.d.i * j) / 1000000);
        long j3 = ve3Var.c;
        y6a y6aVar = new y6a(j, wkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ve3Var.f)).longValue() + j2) - 30000, ve3Var.b, j3 - 1));
        return new v6a(y6aVar, y6aVar);
    }

    @Override // w6a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
