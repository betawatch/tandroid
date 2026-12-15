// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gra implements o4a, dq6 {
    public final /* synthetic */ ira a;

    public /* synthetic */ gra(ira iraVar) {
        this.a = iraVar;
    }

    @Override // o4a
    public final to6 S0() {
        return null;
    }

    @Override // o4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // dq6
    public final boolean d(eq6 eq6Var, boolean z) {
        int intValue = ((Integer) eq6Var.getTag()).intValue();
        ira iraVar = this.a;
        TLObject E = iraVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = ab7.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return iraVar.s.G1.g(tL_chatChannelParticipant, true, !z, eq6Var);
    }

    @Override // o4a
    public final void s(int i) {
        ira iraVar = this.a;
        iraVar.f();
        if (i != 1) {
            return;
        }
        int i2 = iraVar.r - 1;
        iraVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            qsa qsaVar = iraVar.s;
            kra[] kraVarArr = qsaVar.n0;
            if (i3 >= kraVarArr.length) {
                return;
            }
            kra kraVar = kraVarArr[i3];
            if (kraVar.F == 7) {
                if (iraVar.h == 0) {
                    kraVar.w.e(false, true);
                } else {
                    qsaVar.j(kraVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // o4a
    public final to6 u1() {
        return null;
    }

    @Override // o4a
    public final void l2(ArrayList arrayList) {
    }
}
