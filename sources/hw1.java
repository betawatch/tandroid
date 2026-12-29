// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hw1 {
    public es1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(dc7 dc7Var) {
        if (dc7Var == null) {
            return false;
        }
        if (dc7Var.j1() == this.b) {
            return true;
        }
        TLRPC.Message message = this.d;
        if (message == null || dc7Var.k != message) {
            return this.c != 0 && dc7Var.h1() == this.c;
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

    public final void c(dc7 dc7Var) {
        b(dc7Var.j1(), dc7Var.h1());
        this.d = dc7Var.k;
    }
}
