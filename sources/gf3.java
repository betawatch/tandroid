// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gf3 implements a8a {
    public final /* synthetic */ hf3 a;

    public gf3(hf3 hf3Var) {
        this.a = hf3Var;
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        hf3 hf3Var = this.a;
        long j2 = hf3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hf3Var.d.i * j) / 1000000);
        long j3 = hf3Var.c;
        c8a c8aVar = new c8a(j, smc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hf3Var.f)).longValue() + j2) - 30000, hf3Var.b, j3 - 1));
        return new z7a(c8aVar, c8aVar);
    }

    @Override // a8a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
