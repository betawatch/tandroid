// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ay1 {
    public ot1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(hh7 hh7Var) {
        if (hh7Var == null) {
            return false;
        }
        if (hh7Var.i1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || hh7Var.k != message) {
            return this.c != 0 && hh7Var.g1() == this.c;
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

    public final void c(hh7 hh7Var) {
        b(hh7Var.i1(), hh7Var.g1());
        this.d = hh7Var.k;
    }
}
