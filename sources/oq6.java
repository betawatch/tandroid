// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oq6 extends due {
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
    public final /* synthetic */ wq6 l;

    public oq6(wq6 wq6Var) {
        this.l = wq6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // due
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // due
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        wq6 wq6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = wq6Var.E) && i2 < wq6Var.F) || (i2 >= wq6Var.I && i2 < wq6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= wq6Var.F) ? (TLRPC.TL_chatInviteExported) wq6Var.k0.get(i2 - wq6Var.I) : (TLRPC.TL_chatInviteExported) wq6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = wq6Var.V) && i2 < wq6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // due
    public final int c() {
        return this.l.Y;
    }

    @Override // due
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        wq6 wq6Var = this.l;
        f(1, wq6Var.r, sparseIntArray);
        f(2, wq6Var.s, sparseIntArray);
        f(3, wq6Var.w, sparseIntArray);
        f(4, wq6Var.x, sparseIntArray);
        f(5, wq6Var.y, sparseIntArray);
        f(6, wq6Var.M, sparseIntArray);
        f(7, wq6Var.O, sparseIntArray);
        f(8, wq6Var.P, sparseIntArray);
        f(9, wq6Var.R, sparseIntArray);
        f(10, wq6Var.S, sparseIntArray);
        f(11, wq6Var.T, sparseIntArray);
        f(12, wq6Var.Q, sparseIntArray);
        f(13, wq6Var.G, sparseIntArray);
    }
}
