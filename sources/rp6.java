// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rp6 extends xre {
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
    public final /* synthetic */ zp6 l;

    public rp6(zp6 zp6Var) {
        this.l = zp6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // xre
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // xre
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        zp6 zp6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = zp6Var.E) && i2 < zp6Var.F) || (i2 >= zp6Var.I && i2 < zp6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= zp6Var.F) ? (TLRPC.TL_chatInviteExported) zp6Var.k0.get(i2 - zp6Var.I) : (TLRPC.TL_chatInviteExported) zp6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = zp6Var.V) && i2 < zp6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // xre
    public final int c() {
        return this.l.Y;
    }

    @Override // xre
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        zp6 zp6Var = this.l;
        f(1, zp6Var.r, sparseIntArray);
        f(2, zp6Var.s, sparseIntArray);
        f(3, zp6Var.w, sparseIntArray);
        f(4, zp6Var.x, sparseIntArray);
        f(5, zp6Var.y, sparseIntArray);
        f(6, zp6Var.M, sparseIntArray);
        f(7, zp6Var.O, sparseIntArray);
        f(8, zp6Var.P, sparseIntArray);
        f(9, zp6Var.R, sparseIntArray);
        f(10, zp6Var.S, sparseIntArray);
        f(11, zp6Var.T, sparseIntArray);
        f(12, zp6Var.Q, sparseIntArray);
        f(13, zp6Var.G, sparseIntArray);
    }
}
