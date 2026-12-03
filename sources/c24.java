// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c24 extends lp {
    public final /* synthetic */ s44 c;

    public c24(s44 s44Var) {
        this.c = s44Var;
    }

    @Override // lp
    public final int i(int i) {
        s44 s44Var = this.c;
        n44 n44Var = s44Var.A0;
        sc9 adapter = s44Var.E0.getAdapter();
        k44 k44Var = s44Var.z0;
        if (adapter != k44Var) {
            if (i == n44Var.y || !(n44Var.r.get(i) == null || (n44Var.r.get(i) instanceof TLRPC.Document))) {
                return k44Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return k44Var.d;
        }
        if (i == k44Var.s || !(k44Var.h.get(i) == null || (k44Var.h.get(i) instanceof TLRPC.Document))) {
            return k44Var.d;
        }
        return 1;
    }
}
