// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class di2 {
    public final uc0 a;
    public final v5c b;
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

    public di2(int i, uc0 uc0Var, v5c v5cVar, boolean z) {
        int i2 = uc0Var.d;
        this.a = uc0Var;
        this.f = z;
        int a = uc0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        u0f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = uc0Var.b * 1000000;
        long j2 = uc0Var.c;
        String str = egc.a;
        this.e = egc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = v5cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final t2a a(int i) {
        return new t2a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final q2a b(long j) {
        if (this.l == 0) {
            t2a t2aVar = new t2a(0L, this.m);
            return new q2a(t2aVar, t2aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = egc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            t2a a = a(e);
            return new q2a(a, a);
        }
        t2a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new q2a(a2, a(i2)) : new q2a(a2, a2);
    }
}
