// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh2 implements vn6, i2a {
    public final /* synthetic */ qh2 a;

    public /* synthetic */ oh2(qh2 qh2Var) {
        this.a = qh2Var;
    }

    @Override // i2a
    public final boolean D1(int i) {
        return true;
    }

    @Override // i2a
    public final lm6 E0() {
        return null;
    }

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    @Override // vn6
    public final boolean d(wn6 wn6Var, boolean z) {
        int intValue = ((Integer) wn6Var.getTag()).intValue();
        qh2 qh2Var = this.a;
        TLObject E = qh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return qh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, wn6Var);
    }

    @Override // i2a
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

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
    }
}
