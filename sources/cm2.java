// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cm2 {
    public final mf0 a;
    public final z5e b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public cm2(int i, mf0 mf0Var, z5e z5eVar, boolean z) {
        int i2 = mf0Var.d;
        this.a = mf0Var;
        this.f = z;
        int a = mf0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        i4h.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = mf0Var.b * 1000000;
        long j2 = mf0Var.c;
        String str = ghe.a;
        this.e = ghe.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = z5eVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final cha a(int i) {
        return new cha((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final zga b(long j) {
        if (this.l == 0) {
            cha chaVar = new cha(0L, this.m);
            return new zga(chaVar, chaVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ghe.e(this.o, i, true, true);
        if (this.o[e] == i) {
            cha a = a(e);
            return new zga(a, a);
        }
        cha a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new zga(a2, a(i2)) : new zga(a2, a2);
    }
}
