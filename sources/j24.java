// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j24 extends xp {
    public final /* synthetic */ y44 c;

    public j24(y44 y44Var) {
        this.c = y44Var;
    }

    @Override // xp
    public final int i(int i) {
        y44 y44Var = this.c;
        t44 t44Var = y44Var.A0;
        df9 adapter = y44Var.E0.getAdapter();
        q44 q44Var = y44Var.z0;
        if (adapter != q44Var) {
            if (i == t44Var.y || !(t44Var.r.get(i) == null || (t44Var.r.get(i) instanceof TLRPC.Document))) {
                return q44Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return q44Var.d;
        }
        if (i == q44Var.s || !(q44Var.h.get(i) == null || (q44Var.h.get(i) instanceof TLRPC.Document))) {
            return q44Var.d;
        }
        return 1;
    }
}
