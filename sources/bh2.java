// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh2 implements qm6, l0a {
    public final /* synthetic */ dh2 a;

    public /* synthetic */ bh2(dh2 dh2Var) {
        this.a = dh2Var;
    }

    @Override // l0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // l0a
    public final fl6 G0() {
        return null;
    }

    @Override // qm6
    public final boolean a(rm6 rm6Var, boolean z) {
        int intValue = ((Integer) rm6Var.getTag()).intValue();
        dh2 dh2Var = this.a;
        TLObject E = dh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return dh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, rm6Var);
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    @Override // l0a
    public final void o(int i) {
        dh2 dh2Var = this.a;
        eh2 eh2Var = dh2Var.E;
        if (dh2Var.h.e()) {
            return;
        }
        int i2 = dh2Var.r;
        dh2Var.f();
        if (dh2Var.r > i2) {
            eh2Var.C0(i2);
        }
        if (dh2Var.s || dh2Var.r != 0 || i == 0) {
            return;
        }
        eh2Var.b.e(false, true);
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
    }
}
