// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qq6 extends fue {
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
    public final /* synthetic */ yq6 l;

    public qq6(yq6 yq6Var) {
        this.l = yq6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // fue
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        yq6 yq6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = yq6Var.E) && i2 < yq6Var.F) || (i2 >= yq6Var.I && i2 < yq6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= yq6Var.F) ? (TLRPC.TL_chatInviteExported) yq6Var.k0.get(i2 - yq6Var.I) : (TLRPC.TL_chatInviteExported) yq6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = yq6Var.V) && i2 < yq6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // fue
    public final int c() {
        return this.l.Y;
    }

    @Override // fue
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        yq6 yq6Var = this.l;
        f(1, yq6Var.r, sparseIntArray);
        f(2, yq6Var.s, sparseIntArray);
        f(3, yq6Var.w, sparseIntArray);
        f(4, yq6Var.x, sparseIntArray);
        f(5, yq6Var.y, sparseIntArray);
        f(6, yq6Var.M, sparseIntArray);
        f(7, yq6Var.O, sparseIntArray);
        f(8, yq6Var.P, sparseIntArray);
        f(9, yq6Var.R, sparseIntArray);
        f(10, yq6Var.S, sparseIntArray);
        f(11, yq6Var.T, sparseIntArray);
        f(12, yq6Var.Q, sparseIntArray);
        f(13, yq6Var.G, sparseIntArray);
    }
}
