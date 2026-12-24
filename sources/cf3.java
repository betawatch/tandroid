// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cf3 implements v9a {
    public final /* synthetic */ df3 a;

    public cf3(df3 df3Var) {
        this.a = df3Var;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        df3 df3Var = this.a;
        long j2 = df3Var.b;
        BigInteger valueOf = BigInteger.valueOf((df3Var.d.i * j) / 1000000);
        long j3 = df3Var.c;
        x9a x9aVar = new x9a(j, spc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(df3Var.f)).longValue() + j2) - 30000, df3Var.b, j3 - 1));
        return new u9a(x9aVar, x9aVar);
    }

    @Override // v9a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
