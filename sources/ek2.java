// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ek2 {
    public final de0 a;
    public final hcc b;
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

    public ek2(int i, de0 de0Var, hcc hccVar, boolean z) {
        int i2 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        o7f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = de0Var.b * 1000000;
        long j2 = de0Var.c;
        String str = smc.a;
        this.e = smc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = hccVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final c8a a(int i) {
        return new c8a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final z7a b(long j) {
        if (this.l == 0) {
            c8a c8aVar = new c8a(0L, this.m);
            return new z7a(c8aVar, c8aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = smc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            c8a a = a(e);
            return new z7a(a, a);
        }
        c8a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new z7a(a2, a(i2)) : new z7a(a2, a2);
    }
}
