// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ng(int i, a61 a61Var, ky0 ky0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = a61Var;
        this.e = ky0Var;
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
                ol.d3(new oe(tLObject, this.b, (a61) obj2, (ky0) obj, this.c, tL_error));
                break;
            case 1:
                ol.d3(new uz(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                vd2 vd2Var = (vd2) obj2;
                t87 t87Var = (t87) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    ol.d3(new fe7((Object) vd2Var, (Object) t87Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                ol.d3(new uz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                ol.d3(new oe((da7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                zg7 zg7Var = (zg7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == zg7Var.p2) {
                    zg7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        ol.d3(new oc7(zg7Var, (byte) 29));
                    } else {
                        zg7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        zg7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        ol.d3(new fe7((Object) zg7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    zg7Var.n2 = false;
                    break;
                }
                break;
            case 6:
                ol.d3(new ub7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                ol.d3(new uz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ ng(da7 da7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = da7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ ng(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ ng(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
