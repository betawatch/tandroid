// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ah implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ah(int i, o61 o61Var, vy0 vy0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = o61Var;
        this.e = vy0Var;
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
                bm.f3(new bf(tLObject, this.b, (o61) obj2, (vy0) obj, this.c, tL_error));
                break;
            case 1:
                bm.f3(new g00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                ie2 ie2Var = (ie2) obj2;
                bb7 bb7Var = (bb7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    bm.f3(new sg7((Object) ie2Var, (Object) bb7Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                bm.f3(new g00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                bm.f3(new bf((mc7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                mj7 mj7Var = (mj7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == mj7Var.r2) {
                    mj7Var.q2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    byte b2 = 1;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        bm.f3(new yg7(mj7Var, b2));
                    } else {
                        mj7Var.getMessagesStorage().q1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        mj7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                        bm.f3(new sg7((Object) mj7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    mj7Var.p2 = false;
                    break;
                }
                break;
            case 6:
                bm.f3(new he7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                bm.f3(new g00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 12));
                break;
        }
    }

    public /* synthetic */ ah(mc7 mc7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = mc7Var;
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
