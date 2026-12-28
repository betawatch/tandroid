// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hz8 implements if2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ TLRPC.ChatParticipant b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ ProfileActivity e;

    public hz8(ProfileActivity profileActivity, int i, TLRPC.ChatParticipant chatParticipant, boolean z, boolean[] zArr) {
        this.e = profileActivity;
        this.a = i;
        this.b = chatParticipant;
        this.c = z;
        this.d = zArr;
    }

    @Override // if2
    public final void a(qzc qzcVar) {
        ProfileActivity profileActivity = this.e;
        profileActivity.P.m(-profileActivity.i1, qzcVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        vub vubVar;
        boolean z;
        TLRPC.ChannelParticipant tL_channelParticipant;
        int i2 = 0;
        TLRPC.ChatParticipant chatParticipant = this.b;
        ProfileActivity profileActivity = this.e;
        int i3 = this.a;
        if (i3 == 0) {
            if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                if (i == 1) {
                    tL_channelParticipant = new TLRPC.TL_channelParticipantAdmin();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                    tL_channelParticipant.flags |= 4;
                } else {
                    tL_channelParticipant = new TLRPC.TL_channelParticipant();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                }
                tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                tL_chatChannelParticipant.channelParticipant.peer = new tic();
                TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                channelParticipant.peer.user_id = chatParticipant.user_id;
                channelParticipant.date = chatParticipant.date;
                channelParticipant.banned_rights = tL_chatBannedRights;
                channelParticipant.admin_rights = tL_chatAdminRights;
                channelParticipant.rank = str;
            } else if (chatParticipant != null) {
                TLRPC.ChatParticipant tL_chatParticipantAdmin = i == 1 ? new TLRPC.TL_chatParticipantAdmin() : new TLRPC.TL_chatParticipant();
                tL_chatParticipantAdmin.user_id = chatParticipant.user_id;
                tL_chatParticipantAdmin.date = chatParticipant.date;
                tL_chatParticipantAdmin.inviter_id = chatParticipant.inviter_id;
                int indexOf = profileActivity.y2.participants.participants.indexOf(chatParticipant);
                if (indexOf >= 0) {
                    profileActivity.y2.participants.participants.set(indexOf, tL_chatParticipantAdmin);
                }
            }
            if (i != 1 || this.c) {
                return;
            }
            this.d[0] = true;
            return;
        }
        if (i3 == 1 && i == 0 && profileActivity.I2.megagroup && (vubVar = profileActivity.y2) != null && vubVar.participants != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= profileActivity.y2.participants.participants.size()) {
                    z = false;
                    break;
                } else {
                    if (xa7.G1(((TLRPC.TL_chatChannelParticipant) profileActivity.y2.participants.participants.get(i4)).channelParticipant.peer) == chatParticipant.user_id) {
                        vub vubVar2 = profileActivity.y2;
                        vubVar2.participants_count--;
                        vubVar2.participants.participants.remove(i4);
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            vub vubVar3 = profileActivity.y2;
            if (vubVar3 != null && vubVar3.participants != null) {
                while (true) {
                    if (i2 >= profileActivity.y2.participants.participants.size()) {
                        break;
                    }
                    if (profileActivity.y2.participants.participants.get(i2).user_id == chatParticipant.user_id) {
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
