// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hf2 extends yth {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final /* synthetic */ nf2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public hf2(nf2 nf2Var) {
        this.m = nf2Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // yth
    public final boolean a(int i, int i2) {
        return b(i, i2) && this.m.G0 != i2;
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        int i3 = this.h;
        nf2 nf2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= nf2Var.a1 && i2 < nf2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(nf2Var.J.get(i2 - nf2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= nf2Var.X0 && i2 < nf2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(nf2Var.K.get(i2 - nf2Var.X0));
        }
        int i5 = this.d;
        return (i < i5 || i >= this.e || i2 < nf2Var.H0 || i2 >= nf2Var.I0) ? this.b.get(i) == this.c.get(i2) : ((TLObject) this.j.get(i - i5)).equals(nf2Var.I.get(i2 - nf2Var.H0));
    }

    @Override // yth
    public final int c() {
        return this.m.g1;
    }

    @Override // yth
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        nf2 nf2Var = this.m;
        f(1, nf2Var.y0, sparseIntArray);
        f(2, nf2Var.C0, sparseIntArray);
        f(3, nf2Var.D0, sparseIntArray);
        f(4, nf2Var.F0, sparseIntArray);
        f(5, nf2Var.G0, sparseIntArray);
        f(6, nf2Var.J0, sparseIntArray);
        f(7, nf2Var.K0, sparseIntArray);
        f(8, nf2Var.v0, sparseIntArray);
        f(9, nf2Var.w0, sparseIntArray);
        f(10, nf2Var.x0, sparseIntArray);
        f(11, nf2Var.e1, sparseIntArray);
        f(12, nf2Var.f1, sparseIntArray);
        f(13, nf2Var.V, sparseIntArray);
        f(14, nf2Var.W, sparseIntArray);
        f(15, nf2Var.X, sparseIntArray);
        f(16, nf2Var.h0, sparseIntArray);
        f(17, nf2Var.g0, sparseIntArray);
        f(18, nf2Var.i0, sparseIntArray);
        f(19, nf2Var.k0, sparseIntArray);
        f(20, nf2Var.p0, sparseIntArray);
        f(21, nf2Var.l0, sparseIntArray);
        f(22, nf2Var.m0, sparseIntArray);
        int i = 23;
        f(23, nf2Var.n0, sparseIntArray);
        if (nf2Var.x) {
            i = 24;
            f(24, nf2Var.o0, sparseIntArray);
        }
        f(i + 1, nf2Var.j0, sparseIntArray);
        f(i + 2, nf2Var.E0, sparseIntArray);
        f(i + 3, nf2Var.W0, sparseIntArray);
        f(i + 4, nf2Var.Z0, sparseIntArray);
        f(i + 5, nf2Var.c1, sparseIntArray);
        f(i + 6, nf2Var.Q0, sparseIntArray);
        f(i + 7, nf2Var.R0, sparseIntArray);
        f(i + 8, nf2Var.S0, sparseIntArray);
        f(i + 9, nf2Var.T0, sparseIntArray);
        f(i + 10, nf2Var.V0, sparseIntArray);
        f(i + 11, nf2Var.U0, sparseIntArray);
        f(i + 12, nf2Var.d1, sparseIntArray);
        f(i + 13, nf2Var.i1, sparseIntArray);
        f(i + 14, nf2Var.j1, sparseIntArray);
        f(i + 15, nf2Var.k1, sparseIntArray);
        f(i + 16, nf2Var.l1, sparseIntArray);
        f(i + 17, nf2Var.m1, sparseIntArray);
        f(i + 18, nf2Var.q0, sparseIntArray);
        f(i + 19, nf2Var.r0, sparseIntArray);
        f(i + 20, nf2Var.s0, sparseIntArray);
        f(i + 21, nf2Var.t0, sparseIntArray);
        f(i + 22, nf2Var.u0, sparseIntArray);
    }
}
