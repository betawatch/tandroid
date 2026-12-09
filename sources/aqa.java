// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqa implements o3a, ip6 {
    public final /* synthetic */ cqa a;

    public /* synthetic */ aqa(cqa cqaVar) {
        this.a = cqaVar;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // ip6
    public final boolean c(jp6 jp6Var, boolean z) {
        int intValue = ((Integer) jp6Var.getTag()).intValue();
        cqa cqaVar = this.a;
        TLObject E = cqaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = pa7.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return cqaVar.s.G1.g(tL_chatChannelParticipant, true, !z, jp6Var);
    }

    @Override // o3a
    public final void p(int i) {
        cqa cqaVar = this.a;
        cqaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = cqaVar.r - 1;
        cqaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            kra kraVar = cqaVar.s;
            eqa[] eqaVarArr = kraVar.n0;
            if (i3 >= eqaVarArr.length) {
                return;
            }
            eqa eqaVar = eqaVarArr[i3];
            if (eqaVar.F == 7) {
                if (cqaVar.h == 0) {
                    eqaVar.w.e(false, true);
                } else {
                    kraVar.j(eqaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }
}
