// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c7b extends spe {
    public int a;
    public final u6b b;
    public final v86 c;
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

    public c7b(u6b u6bVar, v86 v86Var) {
        this.b = u6bVar;
        this.c = v86Var;
    }

    @Override // spe
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // spe
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        u6b u6bVar = this.b;
        if (i3 == 13 && u6bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && u6bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - u6bVar.J;
        }
        if (i == this.e && i2 == u6bVar.e) {
            return true;
        }
        if (i == this.f && i2 == u6bVar.h) {
            return true;
        }
        if (i == this.g && i2 == u6bVar.r) {
            return true;
        }
        if (i == this.h && i2 == u6bVar.s) {
            return true;
        }
        if (i == this.i && i2 == u6bVar.w) {
            return true;
        }
        if (i == this.j && i2 == u6bVar.x) {
            return true;
        }
        if (i == this.k && i2 == u6bVar.y) {
            return true;
        }
        if (i == this.l && i2 == u6bVar.n) {
            return true;
        }
        if (i == this.m && i2 == u6bVar.E) {
            return true;
        }
        if (i == this.q && i2 == u6bVar.L) {
            return true;
        }
        if (i == this.r && i2 == u6bVar.M) {
            return true;
        }
        if (i == this.s && i2 == u6bVar.N) {
            return true;
        }
        if (i == this.t && i2 == u6bVar.O) {
            return true;
        }
        if (i == this.u && i2 == u6bVar.P) {
            return true;
        }
        if (i == this.v && i2 == u6bVar.Q) {
            return true;
        }
        if (i == this.n && i2 == u6bVar.F) {
            return true;
        }
        if (i == this.o && i2 == u6bVar.G) {
            return true;
        }
        return i == this.p && i2 == u6bVar.H;
    }

    @Override // spe
    public final int c() {
        return this.b.d0;
    }

    @Override // spe
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        u6b u6bVar = this.b;
        this.a = u6bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, u6bVar.d(i3));
        }
        this.e = u6bVar.e;
        this.f = u6bVar.h;
        this.g = u6bVar.r;
        this.h = u6bVar.s;
        this.i = u6bVar.w;
        this.j = u6bVar.x;
        this.k = u6bVar.y;
        this.l = u6bVar.n;
        this.m = u6bVar.E;
        this.w = u6bVar.J;
        this.x = u6bVar.K;
        this.n = u6bVar.F;
        this.o = u6bVar.G;
        this.p = u6bVar.H;
        this.q = u6bVar.L;
        this.r = u6bVar.M;
        this.s = u6bVar.N;
        this.t = u6bVar.O;
        this.u = u6bVar.P;
        this.v = u6bVar.Q;
        u6bVar.E();
        v86 v86Var = this.c;
        int K0 = v86Var.K0();
        int M0 = v86Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (u6bVar.c(K0) != -1 && (m = v86Var.m(K0)) != null) {
                    j = u6bVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        b38.a(this, true).c(u6bVar);
        if (j != -1) {
            while (true) {
                if (i2 >= u6bVar.d0) {
                    i2 = -1;
                    break;
                } else if (u6bVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                v86Var.g1(i2, i);
            }
        }
    }
}
