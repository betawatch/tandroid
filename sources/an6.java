// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class an6 extends toe {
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
    public final /* synthetic */ in6 l;

    public an6(in6 in6Var) {
        this.l = in6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // toe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        in6 in6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = in6Var.E) && i2 < in6Var.F) || (i2 >= in6Var.I && i2 < in6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= in6Var.F) ? (TLRPC.TL_chatInviteExported) in6Var.k0.get(i2 - in6Var.I) : (TLRPC.TL_chatInviteExported) in6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = in6Var.V) && i2 < in6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // toe
    public final int c() {
        return this.l.Y;
    }

    @Override // toe
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        in6 in6Var = this.l;
        f(1, in6Var.r, sparseIntArray);
        f(2, in6Var.s, sparseIntArray);
        f(3, in6Var.w, sparseIntArray);
        f(4, in6Var.x, sparseIntArray);
        f(5, in6Var.y, sparseIntArray);
        f(6, in6Var.M, sparseIntArray);
        f(7, in6Var.O, sparseIntArray);
        f(8, in6Var.P, sparseIntArray);
        f(9, in6Var.R, sparseIntArray);
        f(10, in6Var.S, sparseIntArray);
        f(11, in6Var.T, sparseIntArray);
        f(12, in6Var.Q, sparseIntArray);
        f(13, in6Var.G, sparseIntArray);
    }
}
