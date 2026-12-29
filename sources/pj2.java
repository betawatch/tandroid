// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pj2 {
    public final te0 a;
    public final e0f b;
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

    public pj2(int i, te0 te0Var, e0f e0fVar, boolean z) {
        int i2 = te0Var.d;
        this.a = te0Var;
        this.f = z;
        int a = te0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        wyh.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = te0Var.b * 1000000;
        long j2 = te0Var.c;
        String str = lbf.a;
        this.e = lbf.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = e0fVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final d9a a(int i) {
        return new d9a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final a9a b(long j) {
        if (this.l == 0) {
            d9a d9aVar = new d9a(0L, this.m);
            return new a9a(d9aVar, d9aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = lbf.e(this.o, i, true, true);
        if (this.o[e] == i) {
            d9a a = a(e);
            return new a9a(a, a);
        }
        d9a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new a9a(a2, a(i2)) : new a9a(a2, a2);
    }
}
