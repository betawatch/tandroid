// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class md3 implements a3a {
    public final /* synthetic */ nd3 a;

    public md3(nd3 nd3Var) {
        this.a = nd3Var;
    }

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        nd3 nd3Var = this.a;
        long j2 = nd3Var.b;
        BigInteger valueOf = BigInteger.valueOf((nd3Var.d.i * j) / 1000000);
        long j3 = nd3Var.c;
        c3a c3aVar = new c3a(j, pjf.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(nd3Var.f)).longValue() + j2) - 30000, nd3Var.b, j3 - 1));
        return new z2a(c3aVar, c3aVar);
    }

    @Override // a3a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
