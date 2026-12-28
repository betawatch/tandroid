// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh2 implements jq6, u3a {
    public final /* synthetic */ th2 a;

    public /* synthetic */ rh2(th2 th2Var) {
        this.a = th2Var;
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // jq6
    public final boolean b(kq6 kq6Var, boolean z) {
        int intValue = ((Integer) kq6Var.getTag()).intValue();
        th2 th2Var = this.a;
        TLObject E = th2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return th2Var.H.q0((TLRPC.ChannelParticipant) E, !z, kq6Var);
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // u3a
    public final void q(int i) {
        th2 th2Var = this.a;
        uh2 uh2Var = th2Var.H;
        if (th2Var.h.e()) {
            return;
        }
        int i2 = th2Var.r;
        th2Var.f();
        if (th2Var.r > i2) {
            uh2Var.K0(i2);
        }
        if (th2Var.s || th2Var.r != 0 || i == 0) {
            return;
        }
        uh2Var.b.e(false, true);
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }
}
