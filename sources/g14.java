// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g14 extends xo {
    public final /* synthetic */ w34 c;

    public g14(w34 w34Var) {
        this.c = w34Var;
    }

    @Override // xo
    public final int i(int i) {
        w34 w34Var = this.c;
        r34 r34Var = w34Var.A0;
        cc9 adapter = w34Var.E0.getAdapter();
        o34 o34Var = w34Var.z0;
        if (adapter != o34Var) {
            if (i == r34Var.y || !(r34Var.r.get(i) == null || (r34Var.r.get(i) instanceof TLRPC.Document))) {
                return o34Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return o34Var.d;
        }
        if (i == o34Var.s || !(o34Var.h.get(i) == null || (o34Var.h.get(i) instanceof TLRPC.Document))) {
            return o34Var.d;
        }
        return 1;
    }
}
