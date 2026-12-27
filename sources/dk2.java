// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk2 implements pw6, oca {
    public final /* synthetic */ fk2 a;

    public /* synthetic */ dk2(fk2 fk2Var) {
        this.a = fk2Var;
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // pw6
    public final boolean c(qw6 qw6Var, boolean z) {
        int intValue = ((Integer) qw6Var.getTag()).intValue();
        fk2 fk2Var = this.a;
        TLObject E = fk2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return fk2Var.H.q0((TLRPC.ChannelParticipant) E, !z, qw6Var);
    }

    @Override // oca
    public final void k(int i) {
        fk2 fk2Var = this.a;
        gk2 gk2Var = fk2Var.H;
        if (fk2Var.h.e()) {
            return;
        }
        int i2 = fk2Var.r;
        fk2Var.f();
        if (fk2Var.r > i2) {
            gk2Var.K0(i2);
        }
        if (fk2Var.s || fk2Var.r != 0 || i == 0) {
            return;
        }
        gk2Var.b.e(false, true);
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }
}
