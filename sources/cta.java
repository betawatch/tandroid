// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cta implements l6a, wq6 {
    public final /* synthetic */ eta a;

    public /* synthetic */ cta(eta etaVar) {
        this.a = etaVar;
    }

    @Override // l6a
    public final boolean M1(int i) {
        return true;
    }

    @Override // l6a
    public final kp6 N0() {
        return null;
    }

    @Override // wq6
    public final boolean c(xq6 xq6Var, boolean z) {
        int intValue = ((Integer) xq6Var.getTag()).intValue();
        eta etaVar = this.a;
        TLObject E = etaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = fc7.F1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return etaVar.s.p1.g(tL_chatChannelParticipant, true, !z, xq6Var);
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // l6a
    public final void q(int i) {
        eta etaVar = this.a;
        etaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = etaVar.r - 1;
        etaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            kua kuaVar = etaVar.s;
            gta[] gtaVarArr = kuaVar.V;
            if (i3 >= gtaVarArr.length) {
                return;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar.y == 7) {
                if (etaVar.h == 0) {
                    gtaVar.r.e(false, true);
                } else {
                    kuaVar.j(gtaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
    }
}
