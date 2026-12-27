// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bm2 {
    public final mf0 a;
    public final m4e b;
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

    public bm2(int i, mf0 mf0Var, m4e m4eVar, boolean z) {
        int i2 = mf0Var.d;
        this.a = mf0Var;
        this.f = z;
        int a = mf0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        v2h.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = mf0Var.b * 1000000;
        long j2 = mf0Var.c;
        String str = ufe.a;
        this.e = ufe.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = m4eVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final dga a(int i) {
        return new dga((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final aga b(long j) {
        if (this.l == 0) {
            dga dgaVar = new dga(0L, this.m);
            return new aga(dgaVar, dgaVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ufe.e(this.o, i, true, true);
        if (this.o[e] == i) {
            dga a = a(e);
            return new aga(a, a);
        }
        dga a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new aga(a2, a(i2)) : new aga(a2, a2);
    }
}
