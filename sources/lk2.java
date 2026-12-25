// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk2 implements vw6, vca {
    public final /* synthetic */ nk2 a;

    public /* synthetic */ lk2(nk2 nk2Var) {
        this.a = nk2Var;
    }

    @Override // vca
    public final jv6 G0() {
        return null;
    }

    @Override // vw6
    public final boolean c(ww6 ww6Var, boolean z) {
        int intValue = ((Integer) ww6Var.getTag()).intValue();
        nk2 nk2Var = this.a;
        TLObject E = nk2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return nk2Var.H.p0((TLRPC.ChannelParticipant) E, !z, ww6Var);
    }

    @Override // vca
    public final boolean h1(int i) {
        return true;
    }

    @Override // vca
    public final void l(int i) {
        nk2 nk2Var = this.a;
        ok2 ok2Var = nk2Var.H;
        if (nk2Var.h.e()) {
            return;
        }
        int i2 = nk2Var.r;
        nk2Var.f();
        if (nk2Var.r > i2) {
            ok2Var.K0(i2);
        }
        if (nk2Var.s || nk2Var.r != 0 || i == 0) {
            return;
        }
        ok2Var.b.e(false, true);
    }

    @Override // vca
    public final jv6 t0() {
        return null;
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
    }
}
