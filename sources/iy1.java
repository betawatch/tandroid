// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iy1 {
    public vt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(fi7 fi7Var) {
        if (fi7Var == null) {
            return false;
        }
        if (fi7Var.i1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || fi7Var.k != message) {
            return this.c != 0 && fi7Var.g1() == this.c;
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

    public final void c(fi7 fi7Var) {
        b(fi7Var.i1(), fi7Var.g1());
        this.d = fi7Var.k;
    }
}
