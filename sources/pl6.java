// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pl6 extends yth {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final SparseIntArray h = new SparseIntArray();
    public final SparseIntArray i = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final /* synthetic */ ul6 l;

    public pl6(ul6 ul6Var) {
        this.l = ul6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // yth
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        ul6 ul6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = ul6Var.H) && i2 < ul6Var.I) || (i2 >= ul6Var.L && i2 < ul6Var.M))) {
            cvb cvbVar = (i2 < i4 || i2 >= ul6Var.I) ? (cvb) ul6Var.n0.get(i2 - ul6Var.L) : (cvb) ul6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (cvb) this.k.get(i - this.d) : (cvb) this.j.get(i - i6)).link.equals(cvbVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = ul6Var.Y) && i2 < ul6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // yth
    public final int c() {
        return this.l.b0;
    }

    @Override // yth
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        ul6 ul6Var = this.l;
        f(1, ul6Var.r, sparseIntArray);
        f(2, ul6Var.s, sparseIntArray);
        f(3, ul6Var.w, sparseIntArray);
        f(4, ul6Var.x, sparseIntArray);
        f(5, ul6Var.y, sparseIntArray);
        f(6, ul6Var.P, sparseIntArray);
        f(7, ul6Var.R, sparseIntArray);
        f(8, ul6Var.S, sparseIntArray);
        f(9, ul6Var.U, sparseIntArray);
        f(10, ul6Var.V, sparseIntArray);
        f(11, ul6Var.W, sparseIntArray);
        f(12, ul6Var.T, sparseIntArray);
        f(13, ul6Var.J, sparseIntArray);
    }
}
