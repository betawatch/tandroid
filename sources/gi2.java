// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements wq6, l6a {
    public final /* synthetic */ ii2 a;

    public /* synthetic */ gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override // l6a
    public final boolean M1(int i) {
        return true;
    }

    @Override // l6a
    public final kp6 N0() {
        return null;
    }

    @Override // wq6
    public final boolean c(xq6 xq6Var, boolean z) {
        int intValue = ((Integer) xq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return ii2Var.E.i0((TLRPC.ChannelParticipant) E, !z, xq6Var);
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // l6a
    public final void q(int i) {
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

    @Override // l6a
    public final void k2(ArrayList arrayList) {
    }
}
