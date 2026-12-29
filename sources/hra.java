// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hra implements p5a, er6 {
    public final /* synthetic */ jra a;

    public /* synthetic */ hra(jra jraVar) {
        this.a = jraVar;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // er6
    public final boolean b(fr6 fr6Var, boolean z) {
        int intValue = ((Integer) fr6Var.getTag()).intValue();
        jra jraVar = this.a;
        TLObject E = jraVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = dc7.G1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return jraVar.s.s1.h(tL_chatChannelParticipant, true, !z, fr6Var);
    }

    @Override // p5a
    public final void q(int i) {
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
            nsa nsaVar = jraVar.s;
            lra[] lraVarArr = nsaVar.b0;
            if (i3 >= lraVarArr.length) {
                return;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar.y == 7) {
                if (jraVar.h == 0) {
                    lraVar.r.e(false, true);
                } else {
                    nsaVar.j(lraVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }
}
