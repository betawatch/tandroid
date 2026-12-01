// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h14 extends xo {
    public final /* synthetic */ x34 c;

    public h14(x34 x34Var) {
        this.c = x34Var;
    }

    @Override // xo
    public final int i(int i) {
        x34 x34Var = this.c;
        s34 s34Var = x34Var.A0;
        bc9 adapter = x34Var.E0.getAdapter();
        p34 p34Var = x34Var.z0;
        if (adapter != p34Var) {
            if (i == s34Var.y || !(s34Var.r.get(i) == null || (s34Var.r.get(i) instanceof TLRPC.Document))) {
                return p34Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return p34Var.d;
        }
        if (i == p34Var.s || !(p34Var.h.get(i) == null || (p34Var.h.get(i) instanceof TLRPC.Document))) {
            return p34Var.d;
        }
        return 1;
    }
}
