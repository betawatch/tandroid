// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gf3 implements u7a {
    public final /* synthetic */ hf3 a;

    public gf3(hf3 hf3Var) {
        this.a = hf3Var;
    }

    @Override // u7a
    public final boolean d() {
        return true;
    }

    @Override // u7a
    public final boolean e() {
        return false;
    }

    @Override // u7a
    public final t7a f(long j) {
        hf3 hf3Var = this.a;
        long j2 = hf3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hf3Var.d.i * j) / 1000000);
        long j3 = hf3Var.c;
        w7a w7aVar = new w7a(j, gmc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hf3Var.f)).longValue() + j2) - 30000, hf3Var.b, j3 - 1));
        return new t7a(w7aVar, w7aVar);
    }

    @Override // u7a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
