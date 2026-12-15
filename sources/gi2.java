// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements gq6, r4a {
    public final /* synthetic */ ii2 a;

    public /* synthetic */ gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override // r4a
    public final wo6 S0() {
        return null;
    }

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // gq6
    public final boolean d(hq6 hq6Var, boolean z) {
        int intValue = ((Integer) hq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return ii2Var.E.j0((TLRPC.ChannelParticipant) E, !z, hq6Var);
    }

    @Override // r4a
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

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    @Override // r4a
    public final void l2(ArrayList arrayList) {
    }
}
