// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ek2 {
    public final de0 a;
    public final wbc b;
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

    public ek2(int i, de0 de0Var, wbc wbcVar, boolean z) {
        int i2 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        a7f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = de0Var.b * 1000000;
        long j2 = de0Var.c;
        String str = gmc.a;
        this.e = gmc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = wbcVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final w7a a(int i) {
        return new w7a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final t7a b(long j) {
        if (this.l == 0) {
            w7a w7aVar = new w7a(0L, this.m);
            return new t7a(w7aVar, w7aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = gmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            w7a a = a(e);
            return new t7a(a, a);
        }
        w7a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new t7a(a2, a(i2)) : new t7a(a2, a2);
    }
}
