// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jj2 {
    public final sd0 a;
    public final j9c b;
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

    public jj2(int i, sd0 sd0Var, j9c j9cVar, boolean z) {
        int i2 = sd0Var.d;
        this.a = sd0Var;
        this.f = z;
        int a = sd0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        q4f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = sd0Var.b * 1000000;
        long j2 = sd0Var.c;
        String str = wjc.a;
        this.e = wjc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = j9cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final u5a a(int i) {
        return new u5a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final r5a b(long j) {
        if (this.l == 0) {
            u5a u5aVar = new u5a(0L, this.m);
            return new r5a(u5aVar, u5aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = wjc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            u5a a = a(e);
            return new r5a(a, a);
        }
        u5a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new r5a(a2, a(i2)) : new r5a(a2, a2);
    }
}
