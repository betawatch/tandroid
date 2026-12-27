// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ai(int i, z71 z71Var, d01 d01Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = z71Var;
        this.e = d01Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                an.h3(new cg(tLObject, this.b, (z71) obj2, (d01) obj, this.c, tL_error));
                break;
            case 1:
                an.h3(new k10(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                gg2 gg2Var = (gg2) obj2;
                vh7 vh7Var = (vh7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    an.h3(new sn7((Object) gg2Var, (Object) vh7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                an.h3(new k10(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                an.h3(new cg((fj7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == kq7Var.u2) {
                    kq7Var.t2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        an.h3(new xn7(kq7Var, (byte) 3));
                    } else {
                        kq7Var.getMessagesStorage().r1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        kq7Var.getMessagesStorage().i1(tL_messages_dialogs, 2);
                        an.h3(new sn7((Object) kq7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    kq7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                an.h3(new zk7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                an.h3(new k10(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 12));
                break;
        }
    }

    public /* synthetic */ ai(fj7 fj7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = fj7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ ai(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ ai(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
