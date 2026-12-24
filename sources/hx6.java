// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hx6 extends k7f {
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
    public final /* synthetic */ qx6 l;

    public hx6(qx6 qx6Var) {
        this.l = qx6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // k7f
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // k7f
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        qx6 qx6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = qx6Var.H) && i2 < qx6Var.I) || (i2 >= qx6Var.L && i2 < qx6Var.M))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= qx6Var.I) ? (TLRPC.TL_chatInviteExported) qx6Var.n0.get(i2 - qx6Var.L) : (TLRPC.TL_chatInviteExported) qx6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = qx6Var.Y) && i2 < qx6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // k7f
    public final int c() {
        return this.l.b0;
    }

    @Override // k7f
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        qx6 qx6Var = this.l;
        f(1, qx6Var.r, sparseIntArray);
        f(2, qx6Var.s, sparseIntArray);
        f(3, qx6Var.w, sparseIntArray);
        f(4, qx6Var.x, sparseIntArray);
        f(5, qx6Var.y, sparseIntArray);
        f(6, qx6Var.P, sparseIntArray);
        f(7, qx6Var.R, sparseIntArray);
        f(8, qx6Var.S, sparseIntArray);
        f(9, qx6Var.U, sparseIntArray);
        f(10, qx6Var.V, sparseIntArray);
        f(11, qx6Var.W, sparseIntArray);
        f(12, qx6Var.T, sparseIntArray);
        f(13, qx6Var.J, sparseIntArray);
    }
}
