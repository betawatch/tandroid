// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLMethod_channels_getParticipants e;

    public /* synthetic */ j69(ProfileActivity profileActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod_channels_getParticipants tLMethod_channels_getParticipants, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = tL_error;
        this.d = tLObject;
        this.e = tLMethod_channels_getParticipants;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) this.d;
                    profileActivity.getMessagesController().o4(tL_channels_channelParticipants.users, false);
                    profileActivity.getMessagesController().h4(tL_channels_channelParticipants.chats, false);
                    if (tL_channels_channelParticipants.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new TLRPC.TL_chatParticipants();
                        profileActivity.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                        et7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new ms7(messagesStorage, profileActivity.i1, tL_channels_channelParticipants.participants, (byte) 6));
                    }
                    for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long F1 = fi7.F1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = F1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(F1) < 0) {
                            TLRPC.ChatFull chatFull = profileActivity.y2;
                            if (chatFull.participants == null) {
                                chatFull.participants = new TLRPC.TL_chatParticipants();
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
                profileActivity2.getNotificationCenter().d(new j69(profileActivity2, this.c, this.d, this.e, (byte) 0));
                break;
        }
    }
}
