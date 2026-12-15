// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nq6 extends bue {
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
    public final /* synthetic */ vq6 l;

    public nq6(vq6 vq6Var) {
        this.l = vq6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // bue
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // bue
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        vq6 vq6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = vq6Var.E) && i2 < vq6Var.F) || (i2 >= vq6Var.I && i2 < vq6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= vq6Var.F) ? (TLRPC.TL_chatInviteExported) vq6Var.k0.get(i2 - vq6Var.I) : (TLRPC.TL_chatInviteExported) vq6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = vq6Var.V) && i2 < vq6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // bue
    public final int c() {
        return this.l.Y;
    }

    @Override // bue
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        vq6 vq6Var = this.l;
        f(1, vq6Var.r, sparseIntArray);
        f(2, vq6Var.s, sparseIntArray);
        f(3, vq6Var.w, sparseIntArray);
        f(4, vq6Var.x, sparseIntArray);
        f(5, vq6Var.y, sparseIntArray);
        f(6, vq6Var.M, sparseIntArray);
        f(7, vq6Var.O, sparseIntArray);
        f(8, vq6Var.P, sparseIntArray);
        f(9, vq6Var.R, sparseIntArray);
        f(10, vq6Var.S, sparseIntArray);
        f(11, vq6Var.T, sparseIntArray);
        f(12, vq6Var.Q, sparseIntArray);
        f(13, vq6Var.G, sparseIntArray);
    }
}
