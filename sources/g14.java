// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
