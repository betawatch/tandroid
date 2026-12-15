// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gbb extends due {
    public int a;
    public final yab b;
    public final ob6 c;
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

    public gbb(yab yabVar, ob6 ob6Var) {
        this.b = yabVar;
        this.c = ob6Var;
    }

    @Override // due
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // due
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        yab yabVar = this.b;
        if (i3 == 13 && yabVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && yabVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - yabVar.J;
        }
        if (i == this.e && i2 == yabVar.e) {
            return true;
        }
        if (i == this.f && i2 == yabVar.h) {
            return true;
        }
        if (i == this.g && i2 == yabVar.r) {
            return true;
        }
        if (i == this.h && i2 == yabVar.s) {
            return true;
        }
        if (i == this.i && i2 == yabVar.w) {
            return true;
        }
        if (i == this.j && i2 == yabVar.x) {
            return true;
        }
        if (i == this.k && i2 == yabVar.y) {
            return true;
        }
        if (i == this.l && i2 == yabVar.n) {
            return true;
        }
        if (i == this.m && i2 == yabVar.E) {
            return true;
        }
        if (i == this.q && i2 == yabVar.L) {
            return true;
        }
        if (i == this.r && i2 == yabVar.M) {
            return true;
        }
        if (i == this.s && i2 == yabVar.N) {
            return true;
        }
        if (i == this.t && i2 == yabVar.O) {
            return true;
        }
        if (i == this.u && i2 == yabVar.P) {
            return true;
        }
        if (i == this.v && i2 == yabVar.Q) {
            return true;
        }
        if (i == this.n && i2 == yabVar.F) {
            return true;
        }
        if (i == this.o && i2 == yabVar.G) {
            return true;
        }
        return i == this.p && i2 == yabVar.H;
    }

    @Override // due
    public final int c() {
        return this.b.d0;
    }

    @Override // due
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        yab yabVar = this.b;
        this.a = yabVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, yabVar.d(i3));
        }
        this.e = yabVar.e;
        this.f = yabVar.h;
        this.g = yabVar.r;
        this.h = yabVar.s;
        this.i = yabVar.w;
        this.j = yabVar.x;
        this.k = yabVar.y;
        this.l = yabVar.n;
        this.m = yabVar.E;
        this.w = yabVar.J;
        this.x = yabVar.K;
        this.n = yabVar.F;
        this.o = yabVar.G;
        this.p = yabVar.H;
        this.q = yabVar.L;
        this.r = yabVar.M;
        this.s = yabVar.N;
        this.t = yabVar.O;
        this.u = yabVar.P;
        this.v = yabVar.Q;
        yabVar.E();
        ob6 ob6Var = this.c;
        int K0 = ob6Var.K0();
        int M0 = ob6Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (yabVar.c(K0) != -1 && (m = ob6Var.m(K0)) != null) {
                    j = yabVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        r68.a(this, true).c(yabVar);
        if (j != -1) {
            while (true) {
                if (i2 >= yabVar.d0) {
                    i2 = -1;
                    break;
                } else if (yabVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                ob6Var.g1(i2, i);
            }
        }
    }
}
