// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ei3 implements iga {
    public final /* synthetic */ fi3 a;

    public ei3(fi3 fi3Var) {
        this.a = fi3Var;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        fi3 fi3Var = this.a;
        long j2 = fi3Var.b;
        BigInteger valueOf = BigInteger.valueOf((fi3Var.d.i * j) / 1000000);
        long j3 = fi3Var.c;
        kga kgaVar = new kga(j, swc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(fi3Var.f)).longValue() + j2) - 30000, fi3Var.b, j3 - 1));
        return new hga(kgaVar, kgaVar);
    }

    @Override // iga
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
