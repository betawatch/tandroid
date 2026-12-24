// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cdb extends hxe {
    public int a;
    public final ucb b;
    public final cc6 c;
    public final SparseIntArray d = new SparseIntArray();
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;

    public cdb(ucb ucbVar, cc6 cc6Var) {
        this.b = ucbVar;
        this.c = cc6Var;
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        ucb ucbVar = this.b;
        if (i3 == 13 && ucbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && ucbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - ucbVar.J;
        }
        if (i == this.e && i2 == ucbVar.e) {
            return true;
        }
        if (i == this.f && i2 == ucbVar.h) {
            return true;
        }
        if (i == this.g && i2 == ucbVar.r) {
            return true;
        }
        if (i == this.h && i2 == ucbVar.s) {
            return true;
        }
        if (i == this.i && i2 == ucbVar.w) {
            return true;
        }
        if (i == this.j && i2 == ucbVar.x) {
            return true;
        }
        if (i == this.k && i2 == ucbVar.y) {
            return true;
        }
        if (i == this.l && i2 == ucbVar.n) {
            return true;
        }
        if (i == this.m && i2 == ucbVar.E) {
            return true;
        }
        if (i == this.q && i2 == ucbVar.L) {
            return true;
        }
        if (i == this.r && i2 == ucbVar.M) {
            return true;
        }
        if (i == this.s && i2 == ucbVar.N) {
            return true;
        }
        if (i == this.t && i2 == ucbVar.O) {
            return true;
        }
        if (i == this.u && i2 == ucbVar.P) {
            return true;
        }
        if (i == this.v && i2 == ucbVar.Q) {
            return true;
        }
        if (i == this.n && i2 == ucbVar.F) {
            return true;
        }
        if (i == this.o && i2 == ucbVar.G) {
            return true;
        }
        return i == this.p && i2 == ucbVar.H;
    }

    @Override // hxe
    public final int c() {
        return this.b.d0;
    }

    @Override // hxe
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        ucb ucbVar = this.b;
        this.a = ucbVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, ucbVar.d(i3));
        }
        this.e = ucbVar.e;
        this.f = ucbVar.h;
        this.g = ucbVar.r;
        this.h = ucbVar.s;
        this.i = ucbVar.w;
        this.j = ucbVar.x;
        this.k = ucbVar.y;
        this.l = ucbVar.n;
        this.m = ucbVar.E;
        this.w = ucbVar.J;
        this.x = ucbVar.K;
        this.n = ucbVar.F;
        this.o = ucbVar.G;
        this.p = ucbVar.H;
        this.q = ucbVar.L;
        this.r = ucbVar.M;
        this.s = ucbVar.N;
        this.t = ucbVar.O;
        this.u = ucbVar.P;
        this.v = ucbVar.Q;
        ucbVar.E();
        cc6 cc6Var = this.c;
        int K0 = cc6Var.K0();
        int M0 = cc6Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (ucbVar.c(K0) != -1 && (m = cc6Var.m(K0)) != null) {
                    j = ucbVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        kw7.a(this, true).c(ucbVar);
        if (j != -1) {
            while (true) {
                if (i2 >= ucbVar.d0) {
                    i2 = -1;
                    break;
                } else if (ucbVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                cc6Var.g1(i2, i);
            }
        }
    }
}
