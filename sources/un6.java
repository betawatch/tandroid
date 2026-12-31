// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class un6 extends zth {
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
    public final /* synthetic */ zn6 l;

    public un6(zn6 zn6Var) {
        this.l = zn6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // zth
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // zth
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        zn6 zn6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = zn6Var.H) && i2 < zn6Var.I) || (i2 >= zn6Var.L && i2 < zn6Var.M))) {
            kxb kxbVar = (i2 < i4 || i2 >= zn6Var.I) ? (kxb) zn6Var.n0.get(i2 - zn6Var.L) : (kxb) zn6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (kxb) this.k.get(i - this.d) : (kxb) this.j.get(i - i6)).link.equals(kxbVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = zn6Var.Y) && i2 < zn6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // zth
    public final int c() {
        return this.l.b0;
    }

    @Override // zth
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        zn6 zn6Var = this.l;
        f(1, zn6Var.r, sparseIntArray);
        f(2, zn6Var.s, sparseIntArray);
        f(3, zn6Var.w, sparseIntArray);
        f(4, zn6Var.x, sparseIntArray);
        f(5, zn6Var.y, sparseIntArray);
        f(6, zn6Var.P, sparseIntArray);
        f(7, zn6Var.R, sparseIntArray);
        f(8, zn6Var.S, sparseIntArray);
        f(9, zn6Var.U, sparseIntArray);
        f(10, zn6Var.V, sparseIntArray);
        f(11, zn6Var.W, sparseIntArray);
        f(12, zn6Var.T, sparseIntArray);
        f(13, zn6Var.J, sparseIntArray);
    }
}
