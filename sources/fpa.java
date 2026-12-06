// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpa implements t2a, bo6 {
    public final /* synthetic */ hpa a;

    public /* synthetic */ fpa(hpa hpaVar) {
        this.a = hpaVar;
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // bo6
    public final boolean c(co6 co6Var, boolean z) {
        int intValue = ((Integer) co6Var.getTag()).intValue();
        hpa hpaVar = this.a;
        TLObject E = hpaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = k97.C1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return hpaVar.s.G1.g(tL_chatChannelParticipant, true, !z, co6Var);
    }

    @Override // t2a
    public final void p(int i) {
        hpa hpaVar = this.a;
        hpaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = hpaVar.r - 1;
        hpaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            oqa oqaVar = hpaVar.s;
            jpa[] jpaVarArr = oqaVar.n0;
            if (i3 >= jpaVarArr.length) {
                return;
            }
            jpa jpaVar = jpaVarArr[i3];
            if (jpaVar.F == 7) {
                if (hpaVar.h == 0) {
                    jpaVar.w.e(false, true);
                } else {
                    oqaVar.j(jpaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }
}
