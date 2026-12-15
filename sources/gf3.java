// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gf3 implements x7a {
    public final /* synthetic */ hf3 a;

    public gf3(hf3 hf3Var) {
        this.a = hf3Var;
    }

    @Override // x7a
    public final boolean d() {
        return true;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        hf3 hf3Var = this.a;
        long j2 = hf3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hf3Var.d.i * j) / 1000000);
        long j3 = hf3Var.c;
        z7a z7aVar = new z7a(j, nmc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hf3Var.f)).longValue() + j2) - 30000, hf3Var.b, j3 - 1));
        return new w7a(z7aVar, z7aVar);
    }

    @Override // x7a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
