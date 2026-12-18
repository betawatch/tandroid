// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj2 implements nv6, hca {
    public final /* synthetic */ lj2 a;

    public /* synthetic */ jj2(lj2 lj2Var) {
        this.a = lj2Var;
    }

    @Override // hca
    public final cu6 A0() {
        return null;
    }

    @Override // hca
    public final boolean B1(int i) {
        return true;
    }

    @Override // nv6
    public final boolean c(ov6 ov6Var, boolean z) {
        int intValue = ((Integer) ov6Var.getTag()).intValue();
        lj2 lj2Var = this.a;
        TLObject E = lj2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return lj2Var.H.p0((TLRPC.ChannelParticipant) E, !z, ov6Var);
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    @Override // hca
    public final void o(int i) {
        lj2 lj2Var = this.a;
        mj2 mj2Var = lj2Var.H;
        if (lj2Var.h.e()) {
            return;
        }
        int i2 = lj2Var.r;
        lj2Var.f();
        if (lj2Var.r > i2) {
            mj2Var.K0(i2);
        }
        if (lj2Var.s || lj2Var.r != 0 || i == 0) {
            return;
        }
        mj2Var.b.e(false, true);
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
    }
}
