// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qka implements jy9, kl6 {
    public final /* synthetic */ ska a;

    public /* synthetic */ qka(ska skaVar) {
        this.a = skaVar;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // kl6
    public final boolean a(ll6 ll6Var, boolean z) {
        int intValue = ((Integer) ll6Var.getTag()).intValue();
        ska skaVar = this.a;
        TLObject E = skaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = s67.B1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return skaVar.s.G1.g(tL_chatChannelParticipant, true, !z, ll6Var);
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // jy9
    public final void p(int i) {
        ska skaVar = this.a;
        skaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = skaVar.r - 1;
        skaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            zla zlaVar = skaVar.s;
            uka[] ukaVarArr = zlaVar.n0;
            if (i3 >= ukaVarArr.length) {
                return;
            }
            uka ukaVar = ukaVarArr[i3];
            if (ukaVar.F == 7) {
                if (skaVar.h == 0) {
                    ukaVar.w.e(false, true);
                } else {
                    zlaVar.i(ukaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }
}
