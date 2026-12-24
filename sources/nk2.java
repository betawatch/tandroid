// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk2 implements xw6, vda {
    public final /* synthetic */ pk2 a;

    public /* synthetic */ nk2(pk2 pk2Var) {
        this.a = pk2Var;
    }

    @Override // vda
    public final mv6 H0() {
        return null;
    }

    @Override // xw6
    public final boolean c(yw6 yw6Var, boolean z) {
        int intValue = ((Integer) yw6Var.getTag()).intValue();
        pk2 pk2Var = this.a;
        TLObject E = pk2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return pk2Var.H.p0((TLRPC.ChannelParticipant) E, !z, yw6Var);
    }

    @Override // vda
    public final boolean i1(int i) {
        return true;
    }

    @Override // vda
    public final void l(int i) {
        pk2 pk2Var = this.a;
        qk2 qk2Var = pk2Var.H;
        if (pk2Var.h.e()) {
            return;
        }
        int i2 = pk2Var.r;
        pk2Var.f();
        if (pk2Var.r > i2) {
            qk2Var.K0(i2);
        }
        if (pk2Var.s || pk2Var.r != 0 || i == 0) {
            return;
        }
        qk2Var.b.e(false, true);
    }

    @Override // vda
    public final mv6 u0() {
        return null;
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
    }
}
