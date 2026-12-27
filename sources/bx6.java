// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bx6 extends uqg {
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
    public final /* synthetic */ jx6 l;

    public bx6(jx6 jx6Var) {
        this.l = jx6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // uqg
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // uqg
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        jx6 jx6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = jx6Var.H) && i2 < jx6Var.I) || (i2 >= jx6Var.L && i2 < jx6Var.M))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= jx6Var.I) ? (TLRPC.TL_chatInviteExported) jx6Var.n0.get(i2 - jx6Var.L) : (TLRPC.TL_chatInviteExported) jx6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = jx6Var.Y) && i2 < jx6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // uqg
    public final int c() {
        return this.l.b0;
    }

    @Override // uqg
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        jx6 jx6Var = this.l;
        f(1, jx6Var.r, sparseIntArray);
        f(2, jx6Var.s, sparseIntArray);
        f(3, jx6Var.w, sparseIntArray);
        f(4, jx6Var.x, sparseIntArray);
        f(5, jx6Var.y, sparseIntArray);
        f(6, jx6Var.P, sparseIntArray);
        f(7, jx6Var.R, sparseIntArray);
        f(8, jx6Var.S, sparseIntArray);
        f(9, jx6Var.U, sparseIntArray);
        f(10, jx6Var.V, sparseIntArray);
        f(11, jx6Var.W, sparseIntArray);
        f(12, jx6Var.T, sparseIntArray);
        f(13, jx6Var.J, sparseIntArray);
    }
}
