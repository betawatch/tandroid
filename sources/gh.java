// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gh(int i, c61 c61Var, my0 my0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = c61Var;
        this.e = my0Var;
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
                hm.c3(new hf(tLObject, this.b, (c61) obj2, (my0) obj, this.c, tL_error));
                break;
            case 1:
                hm.c3(new vz(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                ld2 ld2Var = (ld2) obj2;
                s67 s67Var = (s67) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    hm.c3(new gc7((Object) ld2Var, (Object) s67Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                hm.c3(new vz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                hm.c3(new hf((b87) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                ye7 ye7Var = (ye7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == ye7Var.p2) {
                    ye7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        hm.c3(new oa7(ye7Var, (byte) 29));
                    } else {
                        ye7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        ye7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        hm.c3(new gc7((Object) ye7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    ye7Var.n2 = false;
                    break;
                }
                break;
            case 6:
                hm.c3(new u97(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                hm.c3(new vz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ gh(b87 b87Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = b87Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ gh(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ gh(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
