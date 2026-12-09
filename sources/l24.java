// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l24 extends xp {
    public final /* synthetic */ a54 c;

    public l24(a54 a54Var) {
        this.c = a54Var;
    }

    @Override // xp
    public final int i(int i) {
        a54 a54Var = this.c;
        v44 v44Var = a54Var.A0;
        mf9 adapter = a54Var.E0.getAdapter();
        s44 s44Var = a54Var.z0;
        if (adapter != s44Var) {
            if (i == v44Var.y || !(v44Var.r.get(i) == null || (v44Var.r.get(i) instanceof TLRPC.Document))) {
                return s44Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return s44Var.d;
        }
        if (i == s44Var.s || !(s44Var.h.get(i) == null || (s44Var.h.get(i) instanceof TLRPC.Document))) {
            return s44Var.d;
        }
        return 1;
    }
}
