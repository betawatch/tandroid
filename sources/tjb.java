// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tjb extends jpg {
    public int a;
    public final ljb b;
    public final vh6 c;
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

    public tjb(ljb ljbVar, vh6 vh6Var) {
        this.b = ljbVar;
        this.c = vh6Var;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        ljb ljbVar = this.b;
        if (i3 == 13 && ljbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && ljbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - ljbVar.M;
        }
        if (i == this.e && i2 == ljbVar.e) {
            return true;
        }
        if (i == this.f && i2 == ljbVar.h) {
            return true;
        }
        if (i == this.g && i2 == ljbVar.r) {
            return true;
        }
        if (i == this.h && i2 == ljbVar.s) {
            return true;
        }
        if (i == this.i && i2 == ljbVar.w) {
            return true;
        }
        if (i == this.j && i2 == ljbVar.x) {
            return true;
        }
        if (i == this.k && i2 == ljbVar.y) {
            return true;
        }
        if (i == this.l && i2 == ljbVar.n) {
            return true;
        }
        if (i == this.m && i2 == ljbVar.H) {
            return true;
        }
        if (i == this.q && i2 == ljbVar.O) {
            return true;
        }
        if (i == this.r && i2 == ljbVar.P) {
            return true;
        }
        if (i == this.s && i2 == ljbVar.Q) {
            return true;
        }
        if (i == this.t && i2 == ljbVar.R) {
            return true;
        }
        if (i == this.u && i2 == ljbVar.S) {
            return true;
        }
        if (i == this.v && i2 == ljbVar.T) {
            return true;
        }
        if (i == this.n && i2 == ljbVar.I) {
            return true;
        }
        if (i == this.o && i2 == ljbVar.J) {
            return true;
        }
        return i == this.p && i2 == ljbVar.K;
    }

    @Override // jpg
    public final int c() {
        return this.b.g0;
    }

    @Override // jpg
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        ljb ljbVar = this.b;
        this.a = ljbVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, ljbVar.d(i3));
        }
        this.e = ljbVar.e;
        this.f = ljbVar.h;
        this.g = ljbVar.r;
        this.h = ljbVar.s;
        this.i = ljbVar.w;
        this.j = ljbVar.x;
        this.k = ljbVar.y;
        this.l = ljbVar.n;
        this.m = ljbVar.H;
        this.w = ljbVar.M;
        this.x = ljbVar.N;
        this.n = ljbVar.I;
        this.o = ljbVar.J;
        this.p = ljbVar.K;
        this.q = ljbVar.O;
        this.r = ljbVar.P;
        this.s = ljbVar.Q;
        this.t = ljbVar.R;
        this.u = ljbVar.S;
        this.v = ljbVar.T;
        ljbVar.E();
        vh6 vh6Var = this.c;
        int K0 = vh6Var.K0();
        int M0 = vh6Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (ljbVar.c(K0) != -1 && (m = vh6Var.m(K0)) != null) {
                    j = ljbVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        oae.b(this, true).c(ljbVar);
        if (j != -1) {
            while (true) {
                if (i2 >= ljbVar.g0) {
                    i2 = -1;
                    break;
                } else if (ljbVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                vh6Var.g1(i2, i);
            }
        }
    }
}
