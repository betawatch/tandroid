// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gr6 extends hxe {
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
    public final /* synthetic */ or6 l;

    public gr6(or6 or6Var) {
        this.l = or6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        or6 or6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = or6Var.E) && i2 < or6Var.F) || (i2 >= or6Var.I && i2 < or6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= or6Var.F) ? (TLRPC.TL_chatInviteExported) or6Var.k0.get(i2 - or6Var.I) : (TLRPC.TL_chatInviteExported) or6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = or6Var.V) && i2 < or6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // hxe
    public final int c() {
        return this.l.Y;
    }

    @Override // hxe
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        or6 or6Var = this.l;
        f(1, or6Var.r, sparseIntArray);
        f(2, or6Var.s, sparseIntArray);
        f(3, or6Var.w, sparseIntArray);
        f(4, or6Var.x, sparseIntArray);
        f(5, or6Var.y, sparseIntArray);
        f(6, or6Var.M, sparseIntArray);
        f(7, or6Var.O, sparseIntArray);
        f(8, or6Var.P, sparseIntArray);
        f(9, or6Var.R, sparseIntArray);
        f(10, or6Var.S, sparseIntArray);
        f(11, or6Var.T, sparseIntArray);
        f(12, or6Var.Q, sparseIntArray);
        f(13, or6Var.G, sparseIntArray);
    }
}
