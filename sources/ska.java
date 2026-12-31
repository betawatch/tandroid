// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ska implements rz9, mn6 {
    public final /* synthetic */ uka a;

    public /* synthetic */ ska(uka ukaVar) {
        this.a = ukaVar;
    }

    @Override // rz9
    public final bm6 V() {
        return null;
    }

    @Override // mn6
    public final boolean b(nn6 nn6Var, boolean z) {
        int intValue = ((Integer) nn6Var.getTag()).intValue();
        uka ukaVar = this.a;
        TLObject E = ukaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = z77.G1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return ukaVar.s.s1.n(tL_chatChannelParticipant, true, !z, nn6Var);
    }

    @Override // rz9
    public final boolean k1(int i) {
        return true;
    }

    @Override // rz9
    public final bm6 o0() {
        return null;
    }

    @Override // rz9
    public final void r(int i) {
        uka ukaVar = this.a;
        ukaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = ukaVar.r - 1;
        ukaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            tla tlaVar = ukaVar.s;
            wka[] wkaVarArr = tlaVar.b0;
            if (i3 >= wkaVarArr.length) {
                return;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar.y == 7) {
                if (ukaVar.h == 0) {
                    wkaVar.r.e(false, true);
                } else {
                    tlaVar.j(wkaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // rz9
    public final void p1(ArrayList arrayList) {
    }
}
