// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fg(int i, o51 o51Var, yx0 yx0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = o51Var;
        this.e = yx0Var;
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
                gl.d3(new ge(tLObject, this.b, (o51) obj2, (yx0) obj, this.c, tL_error));
                break;
            case 1:
                gl.d3(new hz(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                id2 id2Var = (id2) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    gl.d3(new md7((Object) id2Var, (Object) z77Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                gl.d3(new hz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                gl.d3(new ge((j97) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                fg7 fg7Var = (fg7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == fg7Var.p2) {
                    fg7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        gl.d3(new vb7(fg7Var, (byte) 29));
                    } else {
                        fg7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        fg7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        gl.d3(new md7((Object) fg7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    fg7Var.n2 = false;
                    break;
                }
                break;
            case 6:
                gl.d3(new bb7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                gl.d3(new hz(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ fg(j97 j97Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = j97Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public /* synthetic */ fg(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ fg(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
