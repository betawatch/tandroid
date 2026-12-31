// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sf2 implements zd2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ ig2 f;

    public sf2(ig2 ig2Var, int i, long j, int i2, boolean z, boolean[] zArr) {
        this.f = ig2Var;
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = z;
        this.e = zArr;
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
        this.f.D0(s8dVar);
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ig2 ig2Var = this.f;
        ArrayList arrayList = ig2Var.I;
        long j = this.b;
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1 && i == 0) {
                ig2Var.H0(j);
                return;
            }
            return;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i3);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                if (z77.G1(((TLRPC.ChannelParticipant) tLObject).peer) == j) {
                    TLRPC.ChannelParticipant tL_channelParticipantAdmin = i == 1 ? new TLRPC.TL_channelParticipantAdmin() : new TLRPC.TL_channelParticipant();
                    tL_channelParticipantAdmin.admin_rights = jqbVar;
                    tL_channelParticipantAdmin.banned_rights = tL_chatBannedRights;
                    tL_channelParticipantAdmin.inviter_id = ig2Var.getUserConfig().e();
                    if (j > 0) {
                        wnc wncVar = new wnc();
                        tL_channelParticipantAdmin.peer = wncVar;
                        wncVar.user_id = j;
                    } else {
                        snc sncVar = new snc();
                        tL_channelParticipantAdmin.peer = sncVar;
                        sncVar.channel_id = -j;
                    }
                    tL_channelParticipantAdmin.date = this.c;
                    tL_channelParticipantAdmin.flags |= 4;
                    tL_channelParticipantAdmin.rank = str;
                    arrayList.set(i3, tL_channelParticipantAdmin);
                }
            } else if (tLObject instanceof ksb) {
                ksb ksbVar = (ksb) tLObject;
                ksb msbVar = i == 1 ? new msb() : new lsb();
                msbVar.user_id = ksbVar.user_id;
                msbVar.date = ksbVar.date;
                msbVar.inviter_id = ksbVar.inviter_id;
                int indexOf = ig2Var.r.participants.participants.indexOf(ksbVar);
                if (indexOf >= 0) {
                    ig2Var.r.participants.participants.set(indexOf, msbVar);
                }
                ig2Var.B0();
            }
            i3++;
        }
        if (i != 1 || this.d) {
            return;
        }
        this.e[0] = true;
    }
}
