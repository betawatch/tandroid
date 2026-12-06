// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g24 extends qp {
    public final /* synthetic */ w44 c;

    public g24(w44 w44Var) {
        this.c = w44Var;
    }

    @Override // qp
    public final int i(int i) {
        w44 w44Var = this.c;
        r44 r44Var = w44Var.A0;
        ie9 adapter = w44Var.E0.getAdapter();
        o44 o44Var = w44Var.z0;
        if (adapter != o44Var) {
            if (i == r44Var.y || !(r44Var.r.get(i) == null || (r44Var.r.get(i) instanceof TLRPC.Document))) {
                return o44Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return o44Var.d;
        }
        if (i == o44Var.s || !(o44Var.h.get(i) == null || (o44Var.h.get(i) instanceof TLRPC.Document))) {
            return o44Var.d;
        }
        return 1;
    }
}
