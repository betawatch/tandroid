// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ oxc e;

    public /* synthetic */ f59(ProfileActivity profileActivity, TLRPC.TL_error tL_error, TLObject tLObject, oxc oxcVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = tL_error;
        this.d = tLObject;
        this.e = oxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    hhc hhcVar = (hhc) this.d;
                    profileActivity.getMessagesController().q4(hhcVar.users, false);
                    profileActivity.getMessagesController().j4(hhcVar.chats, false);
                    if (hhcVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new TLRPC.TL_chatParticipants();
                        profileActivity.getMessagesStorage().r1(hhcVar.users, hhcVar.chats, true, true);
                        ms7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new tr7(messagesStorage, profileActivity.i1, hhcVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < hhcVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = hhcVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long F1 = hh7.F1(channelParticipant.peer);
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
                profileActivity2.getNotificationCenter().d(new f59(profileActivity2, this.c, this.d, this.e, (byte) 0));
                break;
        }
    }
}
