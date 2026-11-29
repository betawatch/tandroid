// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ozc implements s1a {
    public final ar9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ozc(ar9 ar9Var, int i, long j, long j2) {
        this.a = ar9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ar9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        ar9 ar9Var = this.a;
        long j2 = this.d - 1;
        long j3 = ifc.j((ar9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = ar9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        u1a u1aVar = new u1a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new r1a(u1aVar, u1aVar);
        }
        long j5 = j3 + 1;
        return new r1a(u1aVar, new u1a(i(j5), (i * j5) + j4));
    }

    @Override // s1a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ifc.a;
        return ifc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
