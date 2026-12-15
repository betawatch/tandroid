// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hra implements p4a, eq6 {
    public final /* synthetic */ jra a;

    public /* synthetic */ hra(jra jraVar) {
        this.a = jraVar;
    }

    @Override // p4a
    public final uo6 S0() {
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // eq6
    public final boolean d(fq6 fq6Var, boolean z) {
        int intValue = ((Integer) fq6Var.getTag()).intValue();
        jra jraVar = this.a;
        TLObject E = jraVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = bb7.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return jraVar.s.G1.g(tL_chatChannelParticipant, true, !z, fq6Var);
    }

    @Override // p4a
    public final void s(int i) {
        jra jraVar = this.a;
        jraVar.f();
        if (i != 1) {
            return;
        }
        int i2 = jraVar.r - 1;
        jraVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            rsa rsaVar = jraVar.s;
            lra[] lraVarArr = rsaVar.n0;
            if (i3 >= lraVarArr.length) {
                return;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar.F == 7) {
                if (jraVar.h == 0) {
                    lraVar.w.e(false, true);
                } else {
                    rsaVar.j(lraVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
    }
}
