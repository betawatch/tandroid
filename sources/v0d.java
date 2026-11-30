// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v0d implements r2a {
    public final yr9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public v0d(yr9 yr9Var, int i, long j, long j2) {
        this.a = yr9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / yr9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        yr9 yr9Var = this.a;
        long j2 = this.d - 1;
        long j3 = egc.j((yr9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = yr9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        t2a t2aVar = new t2a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new q2a(t2aVar, t2aVar);
        }
        long j5 = j3 + 1;
        return new q2a(t2aVar, new t2a(i(j5), (i * j5) + j4));
    }

    @Override // r2a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = egc.a;
        return egc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
