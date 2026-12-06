// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class th2 implements bo6, t2a {
    public final /* synthetic */ vh2 a;

    public /* synthetic */ th2(vh2 vh2Var) {
        this.a = vh2Var;
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // bo6
    public final boolean c(co6 co6Var, boolean z) {
        int intValue = ((Integer) co6Var.getTag()).intValue();
        vh2 vh2Var = this.a;
        TLObject E = vh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return vh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, co6Var);
    }

    @Override // t2a
    public final void p(int i) {
        vh2 vh2Var = this.a;
        wh2 wh2Var = vh2Var.E;
        if (vh2Var.h.e()) {
            return;
        }
        int i2 = vh2Var.r;
        vh2Var.f();
        if (vh2Var.r > i2) {
            wh2Var.C0(i2);
        }
        if (vh2Var.s || vh2Var.r != 0 || i == 0) {
            return;
        }
        wh2Var.b.e(false, true);
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }
}
