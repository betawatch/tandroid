// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j6b extends toe {
    public int a;
    public final b6b b;
    public final a86 c;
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

    public j6b(b6b b6bVar, a86 a86Var) {
        this.b = b6bVar;
        this.c = a86Var;
    }

    @Override // toe
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        b6b b6bVar = this.b;
        if (i3 == 13 && b6bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && b6bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - b6bVar.J;
        }
        if (i == this.e && i2 == b6bVar.e) {
            return true;
        }
        if (i == this.f && i2 == b6bVar.h) {
            return true;
        }
        if (i == this.g && i2 == b6bVar.r) {
            return true;
        }
        if (i == this.h && i2 == b6bVar.s) {
            return true;
        }
        if (i == this.i && i2 == b6bVar.w) {
            return true;
        }
        if (i == this.j && i2 == b6bVar.x) {
            return true;
        }
        if (i == this.k && i2 == b6bVar.y) {
            return true;
        }
        if (i == this.l && i2 == b6bVar.n) {
            return true;
        }
        if (i == this.m && i2 == b6bVar.E) {
            return true;
        }
        if (i == this.q && i2 == b6bVar.L) {
            return true;
        }
        if (i == this.r && i2 == b6bVar.M) {
            return true;
        }
        if (i == this.s && i2 == b6bVar.N) {
            return true;
        }
        if (i == this.t && i2 == b6bVar.O) {
            return true;
        }
        if (i == this.u && i2 == b6bVar.P) {
            return true;
        }
        if (i == this.v && i2 == b6bVar.Q) {
            return true;
        }
        if (i == this.n && i2 == b6bVar.F) {
            return true;
        }
        if (i == this.o && i2 == b6bVar.G) {
            return true;
        }
        return i == this.p && i2 == b6bVar.H;
    }

    @Override // toe
    public final int c() {
        return this.b.d0;
    }

    @Override // toe
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        b6b b6bVar = this.b;
        this.a = b6bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, b6bVar.d(i3));
        }
        this.e = b6bVar.e;
        this.f = b6bVar.h;
        this.g = b6bVar.r;
        this.h = b6bVar.s;
        this.i = b6bVar.w;
        this.j = b6bVar.x;
        this.k = b6bVar.y;
        this.l = b6bVar.n;
        this.m = b6bVar.E;
        this.w = b6bVar.J;
        this.x = b6bVar.K;
        this.n = b6bVar.F;
        this.o = b6bVar.G;
        this.p = b6bVar.H;
        this.q = b6bVar.L;
        this.r = b6bVar.M;
        this.s = b6bVar.N;
        this.t = b6bVar.O;
        this.u = b6bVar.P;
        this.v = b6bVar.Q;
        b6bVar.E();
        a86 a86Var = this.c;
        int K0 = a86Var.K0();
        int M0 = a86Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (b6bVar.c(K0) != -1 && (m = a86Var.m(K0)) != null) {
                    j = b6bVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        l28.a(this, true).c(b6bVar);
        if (j != -1) {
            while (true) {
                if (i2 >= b6bVar.d0) {
                    i2 = -1;
                    break;
                } else if (b6bVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                a86Var.g1(i2, i);
            }
        }
    }
}
