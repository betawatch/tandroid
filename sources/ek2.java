// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ek2 {
    public final de0 a;
    public final dcc b;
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

    public ek2(int i, de0 de0Var, dcc dccVar, boolean z) {
        int i2 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        k7f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = de0Var.b * 1000000;
        long j2 = de0Var.c;
        String str = nmc.a;
        this.e = nmc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = dccVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final z7a a(int i) {
        return new z7a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final w7a b(long j) {
        if (this.l == 0) {
            z7a z7aVar = new z7a(0L, this.m);
            return new w7a(z7aVar, z7aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = nmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            z7a a = a(e);
            return new w7a(a, a);
        }
        z7a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new w7a(a2, a(i2)) : new w7a(a2, a2);
    }
}
