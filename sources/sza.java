// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sza implements vca, vw6 {
    public final /* synthetic */ uza a;

    public /* synthetic */ sza(uza uzaVar) {
        this.a = uzaVar;
    }

    @Override // vca
    public final jv6 G0() {
        return null;
    }

    @Override // vw6
    public final boolean c(ww6 ww6Var, boolean z) {
        int intValue = ((Integer) ww6Var.getTag()).intValue();
        uza uzaVar = this.a;
        TLObject E = uzaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = qh7.F1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return uzaVar.s.s1.h(tL_chatChannelParticipant, true, !z, ww6Var);
    }

    @Override // vca
    public final boolean h1(int i) {
        return true;
    }

    @Override // vca
    public final void l(int i) {
        uza uzaVar = this.a;
        uzaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = uzaVar.r - 1;
        uzaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            a1b a1bVar = uzaVar.s;
            wza[] wzaVarArr = a1bVar.b0;
            if (i3 >= wzaVarArr.length) {
                return;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar.y == 7) {
                if (uzaVar.h == 0) {
                    wzaVar.r.e(false, true);
                } else {
                    a1bVar.j(wzaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // vca
    public final jv6 t0() {
        return null;
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
    }
}
