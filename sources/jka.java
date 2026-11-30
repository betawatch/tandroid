// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jka implements by9, pk6 {
    public final /* synthetic */ lka a;

    public /* synthetic */ jka(lka lkaVar) {
        this.a = lkaVar;
    }

    @Override // by9
    public final boolean C1(int i) {
        return true;
    }

    @Override // by9
    public final ej6 D0() {
        return null;
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // pk6
    public final boolean a(qk6 qk6Var, boolean z) {
        int intValue = ((Integer) qk6Var.getTag()).intValue();
        lka lkaVar = this.a;
        TLObject E = lkaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = y57.B1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return lkaVar.s.G1.g(tL_chatChannelParticipant, true, !z, qk6Var);
    }

    @Override // by9
    public final void p(int i) {
        lka lkaVar = this.a;
        lkaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = lkaVar.r - 1;
        lkaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            sla slaVar = lkaVar.s;
            nka[] nkaVarArr = slaVar.n0;
            if (i3 >= nkaVarArr.length) {
                return;
            }
            nka nkaVar = nkaVarArr[i3];
            if (nkaVar.F == 7) {
                if (lkaVar.h == 0) {
                    nkaVar.w.e(false, true);
                } else {
                    slaVar.i(nkaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
    }
}
