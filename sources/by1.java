// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class by1 {
    public pt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(vh7 vh7Var) {
        if (vh7Var == null) {
            return false;
        }
        if (vh7Var.i1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || vh7Var.k != message) {
            return this.c != 0 && vh7Var.g1() == this.c;
        }
        return true;
    }

    public final boolean b(int i, long j) {
        this.d = null;
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i != 0) {
            return true;
        }
        this.f = false;
        return true;
    }

    public final void c(vh7 vh7Var) {
        b(vh7Var.i1(), vh7Var.g1());
        this.d = vh7Var.k;
    }
}
