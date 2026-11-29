// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh2 implements kl6, jy9 {
    public final /* synthetic */ gh2 a;

    public /* synthetic */ eh2(gh2 gh2Var) {
        this.a = gh2Var;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // kl6
    public final boolean a(ll6 ll6Var, boolean z) {
        int intValue = ((Integer) ll6Var.getTag()).intValue();
        gh2 gh2Var = this.a;
        TLObject E = gh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return gh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, ll6Var);
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // jy9
    public final void p(int i) {
        gh2 gh2Var = this.a;
        hh2 hh2Var = gh2Var.E;
        if (gh2Var.h.e()) {
            return;
        }
        int i2 = gh2Var.r;
        gh2Var.f();
        if (gh2Var.r > i2) {
            hh2Var.C0(i2);
        }
        if (gh2Var.s || gh2Var.r != 0 || i == 0) {
            return;
        }
        hh2Var.b.e(false, true);
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }
}
