// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bi(int i, d81 d81Var, h01 h01Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = d81Var;
        this.e = h01Var;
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
                cn.g3(new dg(tLObject, this.b, (d81) obj2, (h01) obj, this.c, tL_error));
                break;
            case 1:
                cn.g3(new m10(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                ng2 ng2Var = (ng2) obj2;
                qh7 qh7Var = (qh7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    cn.g3(new bn7((Object) ng2Var, (Object) qh7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                cn.g3(new m10(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                cn.g3(new dg((aj7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                cq7 cq7Var = (cq7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == cq7Var.u2) {
                    cq7Var.t2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        cn.g3(new on7(cq7Var, (byte) 3));
                    } else {
                        cq7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        cq7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        cn.g3(new bn7((Object) cq7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    cq7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                cn.g3(new vk7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                cn.g3(new m10(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 12));
                break;
        }
    }

    public /* synthetic */ bi(aj7 aj7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = aj7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ bi(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ bi(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
