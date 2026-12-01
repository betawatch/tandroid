// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh2 implements rm6, k0a {
    public final /* synthetic */ dh2 a;

    public /* synthetic */ bh2(dh2 dh2Var) {
        this.a = dh2Var;
    }

    @Override // k0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    @Override // rm6
    public final boolean a(sm6 sm6Var, boolean z) {
        int intValue = ((Integer) sm6Var.getTag()).intValue();
        dh2 dh2Var = this.a;
        TLObject E = dh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return dh2Var.E.h0((TLRPC.ChannelParticipant) E, !z, sm6Var);
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // k0a
    public final void o(int i) {
        dh2 dh2Var = this.a;
        eh2 eh2Var = dh2Var.E;
        if (dh2Var.h.e()) {
            return;
        }
        int i2 = dh2Var.r;
        dh2Var.f();
        if (dh2Var.r > i2) {
            eh2Var.B0(i2);
        }
        if (dh2Var.s || dh2Var.r != 0 || i == 0) {
            return;
        }
        eh2Var.b.e(false, true);
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
    }
}
