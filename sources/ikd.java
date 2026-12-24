// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ikd implements iha {
    public final sq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ikd(sq2 sq2Var, int i, long j, long j2) {
        this.a = sq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / sq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        sq2 sq2Var = this.a;
        long j2 = this.d - 1;
        long k = ayc.k((sq2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = sq2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        kha khaVar = new kha(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new hha(khaVar, khaVar);
        }
        long j4 = k + 1;
        return new hha(khaVar, new kha(i(j4), (i * j4) + j3));
    }

    @Override // iha
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ayc.a;
        return ayc.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
