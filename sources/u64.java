// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u64 extends xq {
    public final /* synthetic */ i94 c;

    public u64(i94 i94Var) {
        this.c = i94Var;
    }

    @Override // xq
    public final int i(int i) {
        i94 i94Var = this.c;
        d94 d94Var = i94Var.D0;
        un9 adapter = i94Var.H0.getAdapter();
        a94 a94Var = i94Var.C0;
        if (adapter != a94Var) {
            if (i == d94Var.y || !(d94Var.r.get(i) == null || (d94Var.r.get(i) instanceof TLRPC.Document))) {
                return a94Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return a94Var.d;
        }
        if (i == a94Var.s || !(a94Var.h.get(i) == null || (a94Var.h.get(i) instanceof TLRPC.Document))) {
            return a94Var.d;
        }
        return 1;
    }
}
