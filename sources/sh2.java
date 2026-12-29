// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh2 implements er6, p5a {
    public final /* synthetic */ uh2 a;

    public /* synthetic */ sh2(uh2 uh2Var) {
        this.a = uh2Var;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // er6
    public final boolean b(fr6 fr6Var, boolean z) {
        int intValue = ((Integer) fr6Var.getTag()).intValue();
        uh2 uh2Var = this.a;
        TLObject E = uh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return uh2Var.H.q0((TLRPC.ChannelParticipant) E, !z, fr6Var);
    }

    @Override // p5a
    public final void q(int i) {
        uh2 uh2Var = this.a;
        vh2 vh2Var = uh2Var.H;
        if (uh2Var.h.e()) {
            return;
        }
        int i2 = uh2Var.r;
        uh2Var.f();
        if (uh2Var.r > i2) {
            vh2Var.K0(i2);
        }
        if (uh2Var.s || uh2Var.r != 0 || i == 0) {
            return;
        }
        vh2Var.b.e(false, true);
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }
}
