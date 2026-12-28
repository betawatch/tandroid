// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hw1 {
    public cs1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(xa7 xa7Var) {
        if (xa7Var == null) {
            return false;
        }
        if (xa7Var.j1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || xa7Var.k != message) {
            return this.c != 0 && xa7Var.h1() == this.c;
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

    public final void c(xa7 xa7Var) {
        b(xa7Var.j1(), xa7Var.h1());
        this.d = xa7Var.k;
    }
}
