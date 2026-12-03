// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lna implements b1a, ln6 {
    public final /* synthetic */ nna a;

    public /* synthetic */ lna(nna nnaVar) {
        this.a = nnaVar;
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
        nna nnaVar = this.a;
        TLObject E = nnaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = u87.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return nnaVar.s.G1.g(tL_chatChannelParticipant, true, !z, mn6Var);
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // b1a
    public final void o(int i) {
        nna nnaVar = this.a;
        nnaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = nnaVar.r - 1;
        nnaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            uoa uoaVar = nnaVar.s;
            pna[] pnaVarArr = uoaVar.n0;
            if (i3 >= pnaVarArr.length) {
                return;
            }
            pna pnaVar = pnaVarArr[i3];
            if (pnaVar.F == 7) {
                if (nnaVar.h == 0) {
                    pnaVar.w.e(false, true);
                } else {
                    uoaVar.j(pnaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }
}
