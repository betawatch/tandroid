// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cza implements hca, nv6 {
    public final /* synthetic */ fza a;

    public /* synthetic */ cza(fza fzaVar) {
        this.a = fzaVar;
    }

    @Override // hca
    public final cu6 A0() {
        return null;
    }

    @Override // hca
    public final boolean B1(int i) {
        return true;
    }

    @Override // nv6
    public final boolean c(ov6 ov6Var, boolean z) {
        int intValue = ((Integer) ov6Var.getTag()).intValue();
        fza fzaVar = this.a;
        TLObject E = fzaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = ug7.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return fzaVar.s.q1.h(tL_chatChannelParticipant, true, !z, ov6Var);
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    @Override // hca
    public final void o(int i) {
        fza fzaVar = this.a;
        fzaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = fzaVar.r - 1;
        fzaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            m0b m0bVar = fzaVar.s;
            hza[] hzaVarArr = m0bVar.b0;
            if (i3 >= hzaVarArr.length) {
                return;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar.y == 7) {
                if (fzaVar.h == 0) {
                    hzaVar.r.e(false, true);
                } else {
                    m0bVar.j(hzaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
    }
}
