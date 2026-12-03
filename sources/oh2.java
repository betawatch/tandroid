// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh2 implements jn6, a1a {
    public final /* synthetic */ qh2 a;

    public /* synthetic */ oh2(qh2 qh2Var) {
        this.a = qh2Var;
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // jn6
    public final boolean a(kn6 kn6Var, boolean z) {
        int intValue = ((Integer) kn6Var.getTag()).intValue();
        qh2 qh2Var = this.a;
        TLObject E = qh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return qh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, kn6Var);
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // a1a
    public final void o(int i) {
        qh2 qh2Var = this.a;
        rh2 rh2Var = qh2Var.E;
        if (qh2Var.h.e()) {
            return;
        }
        int i2 = qh2Var.r;
        qh2Var.f();
        if (qh2Var.r > i2) {
            rh2Var.C0(i2);
        }
        if (qh2Var.s || qh2Var.r != 0 || i == 0) {
            return;
        }
        rh2Var.b.e(false, true);
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }
}
