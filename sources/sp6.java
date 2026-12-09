// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sp6 extends fse {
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
    public final /* synthetic */ aq6 l;

    public sp6(aq6 aq6Var) {
        this.l = aq6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // fse
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // fse
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        aq6 aq6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = aq6Var.E) && i2 < aq6Var.F) || (i2 >= aq6Var.I && i2 < aq6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= aq6Var.F) ? (TLRPC.TL_chatInviteExported) aq6Var.k0.get(i2 - aq6Var.I) : (TLRPC.TL_chatInviteExported) aq6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = aq6Var.V) && i2 < aq6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // fse
    public final int c() {
        return this.l.Y;
    }

    @Override // fse
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        aq6 aq6Var = this.l;
        f(1, aq6Var.r, sparseIntArray);
        f(2, aq6Var.s, sparseIntArray);
        f(3, aq6Var.w, sparseIntArray);
        f(4, aq6Var.x, sparseIntArray);
        f(5, aq6Var.y, sparseIntArray);
        f(6, aq6Var.M, sparseIntArray);
        f(7, aq6Var.O, sparseIntArray);
        f(8, aq6Var.P, sparseIntArray);
        f(9, aq6Var.R, sparseIntArray);
        f(10, aq6Var.S, sparseIntArray);
        f(11, aq6Var.T, sparseIntArray);
        f(12, aq6Var.Q, sparseIntArray);
        f(13, aq6Var.G, sparseIntArray);
    }
}
