// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh2 implements kn6, b1a {
    public final /* synthetic */ qh2 a;

    public /* synthetic */ oh2(qh2 qh2Var) {
        this.a = qh2Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final am6 D0() {
        return null;
    }

    @Override // kn6
    public final boolean a(ln6 ln6Var, boolean z) {
        int intValue = ((Integer) ln6Var.getTag()).intValue();
        qh2 qh2Var = this.a;
        TLObject E = qh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return qh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, ln6Var);
    }

    @Override // b1a
    public final am6 a1() {
        return null;
    }

    @Override // b1a
    public final void o(int i) {
        qh2 qh2Var = this.a;
        rh2 rh2Var = qh2Var.E;
        if (qh2Var.h.e()) {
            return;
        }
        int i2 = qh2Var.r;
        qh2Var.f();
        if (qh2Var.r > i2) {
            rh2Var.C0(i2);
        }
        if (qh2Var.s || qh2Var.r != 0 || i == 0) {
            return;
        }
        rh2Var.b.e(false, true);
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }
}
