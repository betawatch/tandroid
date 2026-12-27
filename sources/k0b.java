// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0b implements nda, rw6 {
    public final /* synthetic */ m0b a;

    public /* synthetic */ k0b(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // rw6
    public final boolean c(sw6 sw6Var, boolean z) {
        int intValue = ((Integer) sw6Var.getTag()).intValue();
        m0b m0bVar = this.a;
        TLObject E = m0bVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = vh7.F1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return m0bVar.s.s1.h(tL_chatChannelParticipant, true, !z, sw6Var);
    }

    @Override // nda
    public final void k(int i) {
        m0b m0bVar = this.a;
        m0bVar.f();
        if (i != 1) {
            return;
        }
        int i2 = m0bVar.r - 1;
        m0bVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            s1b s1bVar = m0bVar.s;
            o0b[] o0bVarArr = s1bVar.b0;
            if (i3 >= o0bVarArr.length) {
                return;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar.y == 7) {
                if (m0bVar.h == 0) {
                    o0bVar.r.e(false, true);
                } else {
                    s1bVar.j(o0bVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }
}
