// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jna implements a1a, jn6 {
    public final /* synthetic */ lna a;

    public /* synthetic */ jna(lna lnaVar) {
        this.a = lnaVar;
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // jn6
    public final boolean a(kn6 kn6Var, boolean z) {
        int intValue = ((Integer) kn6Var.getTag()).intValue();
        lna lnaVar = this.a;
        TLObject E = lnaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = s87.B1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return lnaVar.s.G1.g(tL_chatChannelParticipant, true, !z, kn6Var);
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // a1a
    public final void o(int i) {
        lna lnaVar = this.a;
        lnaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = lnaVar.r - 1;
        lnaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            toa toaVar = lnaVar.s;
            nna[] nnaVarArr = toaVar.n0;
            if (i3 >= nnaVarArr.length) {
                return;
            }
            nna nnaVar = nnaVarArr[i3];
            if (nnaVar.F == 7) {
                if (lnaVar.h == 0) {
                    nnaVar.w.e(false, true);
                } else {
                    toaVar.i(nnaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }
}
