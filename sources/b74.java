// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b74 extends zq {
    public final /* synthetic */ p94 c;

    public b74(p94 p94Var) {
        this.c = p94Var;
    }

    @Override // zq
    public final int i(int i) {
        p94 p94Var = this.c;
        k94 k94Var = p94Var.D0;
        zo9 adapter = p94Var.H0.getAdapter();
        h94 h94Var = p94Var.C0;
        if (adapter != h94Var) {
            if (i == k94Var.y || !(k94Var.r.get(i) == null || (k94Var.r.get(i) instanceof TLRPC.Document))) {
                return h94Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return h94Var.d;
        }
        if (i == h94Var.s || !(h94Var.h.get(i) == null || (h94Var.h.get(i) instanceof TLRPC.Document))) {
            return h94Var.d;
        }
        return 1;
    }
}
