// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class un6 extends spe {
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
    public final /* synthetic */ co6 l;

    public un6(co6 co6Var) {
        this.l = co6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // spe
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // spe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        co6 co6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = co6Var.E) && i2 < co6Var.F) || (i2 >= co6Var.I && i2 < co6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= co6Var.F) ? (TLRPC.TL_chatInviteExported) co6Var.k0.get(i2 - co6Var.I) : (TLRPC.TL_chatInviteExported) co6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = co6Var.V) && i2 < co6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // spe
    public final int c() {
        return this.l.Y;
    }

    @Override // spe
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        co6 co6Var = this.l;
        f(1, co6Var.r, sparseIntArray);
        f(2, co6Var.s, sparseIntArray);
        f(3, co6Var.w, sparseIntArray);
        f(4, co6Var.x, sparseIntArray);
        f(5, co6Var.y, sparseIntArray);
        f(6, co6Var.M, sparseIntArray);
        f(7, co6Var.O, sparseIntArray);
        f(8, co6Var.P, sparseIntArray);
        f(9, co6Var.R, sparseIntArray);
        f(10, co6Var.S, sparseIntArray);
        f(11, co6Var.T, sparseIntArray);
        f(12, co6Var.Q, sparseIntArray);
        f(13, co6Var.G, sparseIntArray);
    }
}
