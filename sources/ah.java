// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ah(int i, l61 l61Var, ry0 ry0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = l61Var;
        this.e = ry0Var;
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
                bm.g3(new bf(tLObject, this.b, (l61) obj2, (ry0) obj, this.c, tL_error));
                break;
            case 1:
                bm.g3(new h00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                ie2 ie2Var = (ie2) obj2;
                fc7 fc7Var = (fc7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    bm.g3(new ph7((Object) ie2Var, (Object) fc7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                bm.g3(new h00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                bm.g3(new bf((pd7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                pk7 pk7Var = (pk7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == pk7Var.r2) {
                    pk7Var.q2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        bm.g3(new ai7(pk7Var, (byte) 3));
                    } else {
                        pk7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        pk7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        bm.g3(new ph7((Object) pk7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    pk7Var.p2 = false;
                    break;
                }
                break;
            case 6:
                bm.g3(new kf7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                bm.g3(new h00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 12));
                break;
        }
    }

    public /* synthetic */ ah(pd7 pd7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = pd7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ ah(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ ah(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
