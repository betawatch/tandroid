// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ zqd e;

    public /* synthetic */ qx8(ProfileActivity profileActivity, TLRPC.TL_error tL_error, TLObject tLObject, zqd zqdVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = tL_error;
        this.d = tLObject;
        this.e = zqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    m6d m6dVar = (m6d) this.d;
                    profileActivity.getMessagesController().q4(m6dVar.users, false);
                    profileActivity.getMessagesController().j4(m6dVar.chats, false);
                    if (m6dVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new mwb();
                        profileActivity.getMessagesStorage().r1(m6dVar.users, m6dVar.chats, true, true);
                        xl7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new dl7(messagesStorage, profileActivity.i1, m6dVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < m6dVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long G1 = xa7.G1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = G1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(G1) < 0) {
                            vub vubVar = profileActivity.y2;
                            if (vubVar.participants == null) {
                                vubVar.participants = new mwb();
                            }
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                            profileActivity.F1.k(tL_chatChannelParticipant.user_id, tL_chatChannelParticipant);
                        }
                    }
                }
                profileActivity.E1 = false;
                profileActivity.G3();
                profileActivity.w4(true, false);
                break;
            default:
                RectF rectF2 = ProfileActivity.o7;
                ProfileActivity profileActivity2 = this.b;
                profileActivity2.getNotificationCenter().d(new qx8(profileActivity2, this.c, this.d, this.e, (byte) 0));
                break;
        }
    }
}
