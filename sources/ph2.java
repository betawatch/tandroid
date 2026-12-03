// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph2 implements ln6, b1a {
    public final /* synthetic */ rh2 a;

    public /* synthetic */ ph2(rh2 rh2Var) {
        this.a = rh2Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final bm6 D0() {
        return null;
    }

    @Override // ln6
    public final boolean a(mn6 mn6Var, boolean z) {
        int intValue = ((Integer) mn6Var.getTag()).intValue();
        rh2 rh2Var = this.a;
        TLObject E = rh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return rh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, mn6Var);
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // b1a
    public final void o(int i) {
        rh2 rh2Var = this.a;
        sh2 sh2Var = rh2Var.E;
        if (rh2Var.h.e()) {
            return;
        }
        int i2 = rh2Var.r;
        rh2Var.f();
        if (rh2Var.r > i2) {
            sh2Var.C0(i2);
        }
        if (rh2Var.s || rh2Var.r != 0 || i == 0) {
            return;
        }
        sh2Var.b.e(false, true);
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }
}
