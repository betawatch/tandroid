// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements bq6, l4a {
    public final /* synthetic */ ii2 a;

    public /* synthetic */ gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // bq6
    public final boolean d(cq6 cq6Var, boolean z) {
        int intValue = ((Integer) cq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return ii2Var.E.j0((TLRPC.ChannelParticipant) E, !z, cq6Var);
    }

    @Override // l4a
    public final void s(int i) {
        ii2 ii2Var = this.a;
        ji2 ji2Var = ii2Var.E;
        if (ii2Var.h.e()) {
            return;
        }
        int i2 = ii2Var.r;
        ii2Var.f();
        if (ii2Var.r > i2) {
            ji2Var.D0(i2);
        }
        if (ii2Var.s || ii2Var.r != 0 || i == 0) {
            return;
        }
        ji2Var.b.e(false, true);
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }
}
