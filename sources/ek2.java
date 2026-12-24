// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ek2 {
    public final de0 a;
    public final wec b;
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

    public ek2(int i, de0 de0Var, wec wecVar, boolean z) {
        int i2 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        vaf.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = de0Var.b * 1000000;
        long j2 = de0Var.c;
        String str = spc.a;
        this.e = spc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = wecVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final x9a a(int i) {
        return new x9a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final u9a b(long j) {
        if (this.l == 0) {
            x9a x9aVar = new x9a(0L, this.m);
            return new u9a(x9aVar, x9aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = spc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            x9a a = a(e);
            return new u9a(a, a);
        }
        x9a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new u9a(a2, a(i2)) : new u9a(a2, a2);
    }
}
