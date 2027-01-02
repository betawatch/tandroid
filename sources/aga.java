// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aga implements iv9, hl6 {
    public final /* synthetic */ cga a;

    public /* synthetic */ aga(cga cgaVar) {
        this.a = cgaVar;
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // hl6
    public final boolean b(il6 il6Var, boolean z) {
        int intValue = ((Integer) il6Var.getTag()).intValue();
        cga cgaVar = this.a;
        TLObject E = cgaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = n57.G1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return cgaVar.s.s1.n(tL_chatChannelParticipant, true, !z, il6Var);
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // iv9
    public final void x(int i) {
        cga cgaVar = this.a;
        cgaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = cgaVar.r - 1;
        cgaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            yga ygaVar = cgaVar.s;
            ega[] egaVarArr = ygaVar.b0;
            if (i3 >= egaVarArr.length) {
                return;
            }
            ega egaVar = egaVarArr[i3];
            if (egaVar.y == 7) {
                if (cgaVar.h == 0) {
                    egaVar.r.e(false, true);
                } else {
                    ygaVar.j(egaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }
}
