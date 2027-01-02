// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iza extends yth {
    public int a;
    public final bza b;
    public final h66 c;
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

    public iza(bza bzaVar, h66 h66Var) {
        this.b = bzaVar;
        this.c = h66Var;
    }

    @Override // yth
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        bza bzaVar = this.b;
        if (i3 == 13 && bzaVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && bzaVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - bzaVar.M;
        }
        if (i == this.e && i2 == bzaVar.e) {
            return true;
        }
        if (i == this.f && i2 == bzaVar.h) {
            return true;
        }
        if (i == this.g && i2 == bzaVar.r) {
            return true;
        }
        if (i == this.h && i2 == bzaVar.s) {
            return true;
        }
        if (i == this.i && i2 == bzaVar.w) {
            return true;
        }
        if (i == this.j && i2 == bzaVar.x) {
            return true;
        }
        if (i == this.k && i2 == bzaVar.y) {
            return true;
        }
        if (i == this.l && i2 == bzaVar.n) {
            return true;
        }
        if (i == this.m && i2 == bzaVar.H) {
            return true;
        }
        if (i == this.q && i2 == bzaVar.O) {
            return true;
        }
        if (i == this.r && i2 == bzaVar.P) {
            return true;
        }
        if (i == this.s && i2 == bzaVar.Q) {
            return true;
        }
        if (i == this.t && i2 == bzaVar.R) {
            return true;
        }
        if (i == this.u && i2 == bzaVar.S) {
            return true;
        }
        if (i == this.v && i2 == bzaVar.T) {
            return true;
        }
        if (i == this.n && i2 == bzaVar.I) {
            return true;
        }
        if (i == this.o && i2 == bzaVar.J) {
            return true;
        }
        return i == this.p && i2 == bzaVar.K;
    }

    @Override // yth
    public final int c() {
        return this.b.g0;
    }

    @Override // yth
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        bza bzaVar = this.b;
        this.a = bzaVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, bzaVar.d(i3));
        }
        this.e = bzaVar.e;
        this.f = bzaVar.h;
        this.g = bzaVar.r;
        this.h = bzaVar.s;
        this.i = bzaVar.w;
        this.j = bzaVar.x;
        this.k = bzaVar.y;
        this.l = bzaVar.n;
        this.m = bzaVar.H;
        this.w = bzaVar.M;
        this.x = bzaVar.N;
        this.n = bzaVar.I;
        this.o = bzaVar.J;
        this.p = bzaVar.K;
        this.q = bzaVar.O;
        this.r = bzaVar.P;
        this.s = bzaVar.Q;
        this.t = bzaVar.R;
        this.u = bzaVar.S;
        this.v = bzaVar.T;
        bzaVar.E();
        h66 h66Var = this.c;
        int K0 = h66Var.K0();
        int M0 = h66Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (bzaVar.c(K0) != -1 && (m = h66Var.m(K0)) != null) {
                    j = bzaVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        vp7.a(this, true).c(bzaVar);
        if (j != -1) {
            while (true) {
                if (i2 >= bzaVar.g0) {
                    i2 = -1;
                    break;
                } else if (bzaVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                h66Var.g1(i2, i);
            }
        }
    }
}
