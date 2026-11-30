// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements tl6, iz9 {
    public final /* synthetic */ kg2 a;

    public /* synthetic */ ig2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // tl6
    public final boolean a(ul6 ul6Var, boolean z) {
        int intValue = ((Integer) ul6Var.getTag()).intValue();
        kg2 kg2Var = this.a;
        TLObject E = kg2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return kg2Var.E.h0((TLRPC.ChannelParticipant) E, !z, ul6Var);
    }

    @Override // iz9
    public final void p(int i) {
        kg2 kg2Var = this.a;
        lg2 lg2Var = kg2Var.E;
        if (kg2Var.h.e()) {
            return;
        }
        int i2 = kg2Var.r;
        kg2Var.f();
        if (kg2Var.r > i2) {
            lg2Var.B0(i2);
        }
        if (kg2Var.s || kg2Var.r != 0 || i == 0) {
            return;
        }
        lg2Var.b.e(false, true);
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }
}
