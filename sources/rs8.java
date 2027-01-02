// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rs8 implements ed2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qnb b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ ProfileActivity e;

    public rs8(ProfileActivity profileActivity, int i, qnb qnbVar, boolean z, boolean[] zArr) {
        this.e = profileActivity;
        this.a = i;
        this.b = qnbVar;
        this.c = z;
        this.d = zArr;
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
        ProfileActivity profileActivity = this.e;
        profileActivity.P.m(-profileActivity.i1, w8dVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        nlb nlbVar;
        boolean z;
        TLRPC.ChannelParticipant tL_channelParticipant;
        int i2 = 0;
        qnb qnbVar = this.b;
        ProfileActivity profileActivity = this.e;
        int i3 = this.a;
        if (i3 == 0) {
            if (qnbVar instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) qnbVar;
                if (i == 1) {
                    tL_channelParticipant = new TLRPC.TL_channelParticipantAdmin();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                    tL_channelParticipant.flags |= 4;
                } else {
                    tL_channelParticipant = new TLRPC.TL_channelParticipant();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                }
                tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                tL_chatChannelParticipant.channelParticipant.peer = new umc();
                TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                channelParticipant.peer.user_id = qnbVar.user_id;
                channelParticipant.date = qnbVar.date;
                channelParticipant.banned_rights = mlbVar;
                channelParticipant.admin_rights = klbVar;
                channelParticipant.rank = str;
            } else if (qnbVar != null) {
                qnb snbVar = i == 1 ? new snb() : new rnb();
                snbVar.user_id = qnbVar.user_id;
                snbVar.date = qnbVar.date;
                snbVar.inviter_id = qnbVar.inviter_id;
                int indexOf = profileActivity.y2.participants.participants.indexOf(qnbVar);
                if (indexOf >= 0) {
                    profileActivity.y2.participants.participants.set(indexOf, snbVar);
                }
            }
            if (i != 1 || this.c) {
                return;
            }
            this.d[0] = true;
            return;
        }
        if (i3 == 1 && i == 0 && profileActivity.I2.megagroup && (nlbVar = profileActivity.y2) != null && nlbVar.participants != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= profileActivity.y2.participants.participants.size()) {
                    z = false;
                    break;
                } else {
                    if (n57.G1(((TLRPC.TL_chatChannelParticipant) profileActivity.y2.participants.participants.get(i4)).channelParticipant.peer) == qnbVar.user_id) {
                        nlb nlbVar2 = profileActivity.y2;
                        nlbVar2.participants_count--;
                        nlbVar2.participants.participants.remove(i4);
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            nlb nlbVar3 = profileActivity.y2;
            if (nlbVar3 != null && nlbVar3.participants != null) {
                while (true) {
                    if (i2 >= profileActivity.y2.participants.participants.size()) {
                        break;
                    }
                    if (profileActivity.y2.participants.participants.get(i2).user_id == qnbVar.user_id) {
                        profileActivity.y2.participants.participants.remove(i2);
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z) {
                profileActivity.z4(true);
                profileActivity.C4();
                profileActivity.d.f();
            }
        }
    }
}
