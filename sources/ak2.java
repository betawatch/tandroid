// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ak2 extends jpg {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final /* synthetic */ gk2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public ak2(gk2 gk2Var) {
        this.m = gk2Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return b(i, i2) && this.m.G0 != i2;
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        int i3 = this.h;
        gk2 gk2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= gk2Var.a1 && i2 < gk2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(gk2Var.J.get(i2 - gk2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= gk2Var.X0 && i2 < gk2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(gk2Var.K.get(i2 - gk2Var.X0));
        }
        int i5 = this.d;
        return (i < i5 || i >= this.e || i2 < gk2Var.H0 || i2 >= gk2Var.I0) ? this.b.get(i) == this.c.get(i2) : ((TLObject) this.j.get(i - i5)).equals(gk2Var.I.get(i2 - gk2Var.H0));
    }

    @Override // jpg
    public final int c() {
        return this.m.g1;
    }

    @Override // jpg
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        gk2 gk2Var = this.m;
        f(1, gk2Var.y0, sparseIntArray);
        f(2, gk2Var.C0, sparseIntArray);
        f(3, gk2Var.D0, sparseIntArray);
        f(4, gk2Var.F0, sparseIntArray);
        f(5, gk2Var.G0, sparseIntArray);
        f(6, gk2Var.J0, sparseIntArray);
        f(7, gk2Var.K0, sparseIntArray);
        f(8, gk2Var.v0, sparseIntArray);
        f(9, gk2Var.w0, sparseIntArray);
        f(10, gk2Var.x0, sparseIntArray);
        f(11, gk2Var.e1, sparseIntArray);
        f(12, gk2Var.f1, sparseIntArray);
        f(13, gk2Var.V, sparseIntArray);
        f(14, gk2Var.W, sparseIntArray);
        f(15, gk2Var.X, sparseIntArray);
        f(16, gk2Var.h0, sparseIntArray);
        f(17, gk2Var.g0, sparseIntArray);
        f(18, gk2Var.i0, sparseIntArray);
        f(19, gk2Var.k0, sparseIntArray);
        f(20, gk2Var.p0, sparseIntArray);
        f(21, gk2Var.l0, sparseIntArray);
        f(22, gk2Var.m0, sparseIntArray);
        int i = 23;
        f(23, gk2Var.n0, sparseIntArray);
        if (gk2Var.x) {
            i = 24;
            f(24, gk2Var.o0, sparseIntArray);
        }
        f(i + 1, gk2Var.j0, sparseIntArray);
        f(i + 2, gk2Var.E0, sparseIntArray);
        f(i + 3, gk2Var.W0, sparseIntArray);
        f(i + 4, gk2Var.Z0, sparseIntArray);
        f(i + 5, gk2Var.c1, sparseIntArray);
        f(i + 6, gk2Var.Q0, sparseIntArray);
        f(i + 7, gk2Var.R0, sparseIntArray);
        f(i + 8, gk2Var.S0, sparseIntArray);
        f(i + 9, gk2Var.T0, sparseIntArray);
        f(i + 10, gk2Var.V0, sparseIntArray);
        f(i + 11, gk2Var.U0, sparseIntArray);
        f(i + 12, gk2Var.d1, sparseIntArray);
        f(i + 13, gk2Var.i1, sparseIntArray);
        f(i + 14, gk2Var.j1, sparseIntArray);
        f(i + 15, gk2Var.k1, sparseIntArray);
        f(i + 16, gk2Var.l1, sparseIntArray);
        f(i + 17, gk2Var.m1, sparseIntArray);
        f(i + 18, gk2Var.q0, sparseIntArray);
        f(i + 19, gk2Var.r0, sparseIntArray);
        f(i + 20, gk2Var.s0, sparseIntArray);
        f(i + 21, gk2Var.t0, sparseIntArray);
        f(i + 22, gk2Var.u0, sparseIntArray);
    }
}
