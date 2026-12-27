// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lza implements oca, pw6 {
    public final /* synthetic */ nza a;

    public /* synthetic */ lza(nza nzaVar) {
        this.a = nzaVar;
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // pw6
    public final boolean c(qw6 qw6Var, boolean z) {
        int intValue = ((Integer) qw6Var.getTag()).intValue();
        nza nzaVar = this.a;
        TLObject E = nzaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = hh7.F1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return nzaVar.s.s1.h(tL_chatChannelParticipant, true, !z, qw6Var);
    }

    @Override // oca
    public final void k(int i) {
        nza nzaVar = this.a;
        nzaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = nzaVar.r - 1;
        nzaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            t0b t0bVar = nzaVar.s;
            pza[] pzaVarArr = t0bVar.b0;
            if (i3 >= pzaVarArr.length) {
                return;
            }
            pza pzaVar = pzaVarArr[i3];
            if (pzaVar.y == 7) {
                if (nzaVar.h == 0) {
                    pzaVar.r.e(false, true);
                } else {
                    t0bVar.j(pzaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }
}
