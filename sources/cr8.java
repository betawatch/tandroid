// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ b3e e;

    public /* synthetic */ cr8(ProfileActivity profileActivity, bvb bvbVar, TLObject tLObject, b3e b3eVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = bvbVar;
        this.d = tLObject;
        this.e = b3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                if (this.c == null) {
                    mhd mhdVar = (mhd) this.d;
                    profileActivity.getMessagesController().o4(mhdVar.users, false);
                    profileActivity.getMessagesController().h4(mhdVar.chats, false);
                    if (mhdVar.users.size() < 200) {
                        profileActivity.G1 = true;
                    }
                    if (this.e.offset == 0) {
                        profileActivity.F1.b();
                        profileActivity.y2.participants = new ynb();
                        profileActivity.getMessagesStorage().s1(mhdVar.users, mhdVar.chats, true, true);
                        hg7 messagesStorage = profileActivity.getMessagesStorage();
                        messagesStorage.a.b(new of7(messagesStorage, profileActivity.i1, mhdVar.participants, (byte) 6));
                    }
                    for (int i = 0; i < mhdVar.participants.size(); i++) {
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                        TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i);
                        tL_chatChannelParticipant.channelParticipant = channelParticipant;
                        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
                        long G1 = n57.G1(channelParticipant.peer);
                        tL_chatChannelParticipant.user_id = G1;
                        tL_chatChannelParticipant.date = tL_chatChannelParticipant.channelParticipant.date;
                        if (profileActivity.F1.h(G1) < 0) {
                            nlb nlbVar = profileActivity.y2;
                            if (nlbVar.participants == null) {
                                nlbVar.participants = new ynb();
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
                profileActivity2.getNotificationCenter().d(new cr8(profileActivity2, this.c, this.d, this.e, (byte) 0));
                break;
        }
    }
}
