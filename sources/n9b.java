// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n9b extends uhh {
    public int a;
    public final f9b b;
    public final tb6 c;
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

    public n9b(f9b f9bVar, tb6 tb6Var) {
        this.b = f9bVar;
        this.c = tb6Var;
    }

    @Override // uhh
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // uhh
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        f9b f9bVar = this.b;
        if (i3 == 13 && f9bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && f9bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - f9bVar.M;
        }
        if (i == this.e && i2 == f9bVar.e) {
            return true;
        }
        if (i == this.f && i2 == f9bVar.h) {
            return true;
        }
        if (i == this.g && i2 == f9bVar.r) {
            return true;
        }
        if (i == this.h && i2 == f9bVar.s) {
            return true;
        }
        if (i == this.i && i2 == f9bVar.w) {
            return true;
        }
        if (i == this.j && i2 == f9bVar.x) {
            return true;
        }
        if (i == this.k && i2 == f9bVar.y) {
            return true;
        }
        if (i == this.l && i2 == f9bVar.n) {
            return true;
        }
        if (i == this.m && i2 == f9bVar.H) {
            return true;
        }
        if (i == this.q && i2 == f9bVar.O) {
            return true;
        }
        if (i == this.r && i2 == f9bVar.P) {
            return true;
        }
        if (i == this.s && i2 == f9bVar.Q) {
            return true;
        }
        if (i == this.t && i2 == f9bVar.R) {
            return true;
        }
        if (i == this.u && i2 == f9bVar.S) {
            return true;
        }
        if (i == this.v && i2 == f9bVar.T) {
            return true;
        }
        if (i == this.n && i2 == f9bVar.I) {
            return true;
        }
        if (i == this.o && i2 == f9bVar.J) {
            return true;
        }
        return i == this.p && i2 == f9bVar.K;
    }

    @Override // uhh
    public final int c() {
        return this.b.g0;
    }

    @Override // uhh
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        f9b f9bVar = this.b;
        this.a = f9bVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, f9bVar.d(i3));
        }
        this.e = f9bVar.e;
        this.f = f9bVar.h;
        this.g = f9bVar.r;
        this.h = f9bVar.s;
        this.i = f9bVar.w;
        this.j = f9bVar.x;
        this.k = f9bVar.y;
        this.l = f9bVar.n;
        this.m = f9bVar.H;
        this.w = f9bVar.M;
        this.x = f9bVar.N;
        this.n = f9bVar.I;
        this.o = f9bVar.J;
        this.p = f9bVar.K;
        this.q = f9bVar.O;
        this.r = f9bVar.P;
        this.s = f9bVar.Q;
        this.t = f9bVar.R;
        this.u = f9bVar.S;
        this.v = f9bVar.T;
        f9bVar.E();
        tb6 tb6Var = this.c;
        int K0 = tb6Var.K0();
        int M0 = tb6Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (f9bVar.c(K0) != -1 && (m = tb6Var.m(K0)) != null) {
                    j = f9bVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        s2f.b(this, true).c(f9bVar);
        if (j != -1) {
            while (true) {
                if (i2 >= f9bVar.g0) {
                    i2 = -1;
                    break;
                } else if (f9bVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                tb6Var.g1(i2, i);
            }
        }
    }
}
