// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf2 implements hl6, iv9 {
    public final /* synthetic */ mf2 a;

    public /* synthetic */ kf2(mf2 mf2Var) {
        this.a = mf2Var;
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // hl6
    public final boolean b(il6 il6Var, boolean z) {
        int intValue = ((Integer) il6Var.getTag()).intValue();
        mf2 mf2Var = this.a;
        TLObject E = mf2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return mf2Var.H.p0((TLRPC.ChannelParticipant) E, !z, il6Var);
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // iv9
    public final void x(int i) {
        mf2 mf2Var = this.a;
        nf2 nf2Var = mf2Var.H;
        if (mf2Var.h.e()) {
            return;
        }
        int i2 = mf2Var.r;
        mf2Var.f();
        if (mf2Var.r > i2) {
            nf2Var.K0(i2);
        }
        if (mf2Var.s || mf2Var.r != 0 || i == 0) {
            return;
        }
        nf2Var.b.e(false, true);
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }
}
