// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o34 extends kq {
    public final /* synthetic */ u54 c;

    public o34(u54 u54Var) {
        this.c = u54Var;
    }

    @Override // kq
    public final int i(int i) {
        u54 u54Var = this.c;
        p54 p54Var = u54Var.D0;
        gh9 adapter = u54Var.H0.getAdapter();
        m54 m54Var = u54Var.C0;
        if (adapter != m54Var) {
            if (i == p54Var.y || !(p54Var.r.get(i) == null || (p54Var.r.get(i) instanceof TLRPC.Document))) {
                return m54Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return m54Var.d;
        }
        if (i == m54Var.s || !(m54Var.h.get(i) == null || (m54Var.h.get(i) instanceof TLRPC.Document))) {
            return m54Var.d;
        }
        return 1;
    }
}
