// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements eq6, p4a {
    public final /* synthetic */ ii2 a;

    public /* synthetic */ gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override // p4a
    public final uo6 S0() {
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // eq6
    public final boolean d(fq6 fq6Var, boolean z) {
        int intValue = ((Integer) fq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return ii2Var.E.j0((TLRPC.ChannelParticipant) E, !z, fq6Var);
    }

    @Override // p4a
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

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
    }
}
