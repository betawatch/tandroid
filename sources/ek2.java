// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek2 implements rw6, nda {
    public final /* synthetic */ gk2 a;

    public /* synthetic */ ek2(gk2 gk2Var) {
        this.a = gk2Var;
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // rw6
    public final boolean c(sw6 sw6Var, boolean z) {
        int intValue = ((Integer) sw6Var.getTag()).intValue();
        gk2 gk2Var = this.a;
        TLObject E = gk2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return gk2Var.H.q0((TLRPC.ChannelParticipant) E, !z, sw6Var);
    }

    @Override // nda
    public final void k(int i) {
        gk2 gk2Var = this.a;
        hk2 hk2Var = gk2Var.H;
        if (gk2Var.h.e()) {
            return;
        }
        int i2 = gk2Var.r;
        gk2Var.f();
        if (gk2Var.r > i2) {
            hk2Var.K0(i2);
        }
        if (gk2Var.s || gk2Var.r != 0 || i == 0) {
            return;
        }
        hk2Var.b.e(false, true);
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }
}
