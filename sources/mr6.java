// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mr6 extends klh {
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
    public final /* synthetic */ sr6 l;

    public mr6(sr6 sr6Var) {
        this.l = sr6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // klh
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // klh
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        sr6 sr6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = sr6Var.H) && i2 < sr6Var.I) || (i2 >= sr6Var.L && i2 < sr6Var.M))) {
            o2c o2cVar = (i2 < i4 || i2 >= sr6Var.I) ? (o2c) sr6Var.n0.get(i2 - sr6Var.L) : (o2c) sr6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (o2c) this.k.get(i - this.d) : (o2c) this.j.get(i - i6)).link.equals(o2cVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = sr6Var.Y) && i2 < sr6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // klh
    public final int c() {
        return this.l.b0;
    }

    @Override // klh
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        sr6 sr6Var = this.l;
        f(1, sr6Var.r, sparseIntArray);
        f(2, sr6Var.s, sparseIntArray);
        f(3, sr6Var.w, sparseIntArray);
        f(4, sr6Var.x, sparseIntArray);
        f(5, sr6Var.y, sparseIntArray);
        f(6, sr6Var.P, sparseIntArray);
        f(7, sr6Var.R, sparseIntArray);
        f(8, sr6Var.S, sparseIntArray);
        f(9, sr6Var.U, sparseIntArray);
        f(10, sr6Var.V, sparseIntArray);
        f(11, sr6Var.W, sparseIntArray);
        f(12, sr6Var.T, sparseIntArray);
        f(13, sr6Var.J, sparseIntArray);
    }
}
