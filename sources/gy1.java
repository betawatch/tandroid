// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gy1 {
    public tt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(qh7 qh7Var) {
        if (qh7Var == null) {
            return false;
        }
        if (qh7Var.i1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || qh7Var.k != message) {
            return this.c != 0 && qh7Var.g1() == this.c;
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

    public final void c(qh7 qh7Var) {
        b(qh7Var.i1(), qh7Var.g1());
        this.d = qh7Var.k;
    }
}
