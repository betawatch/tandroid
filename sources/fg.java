// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fg(int i, d51 d51Var, nx0 nx0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = d51Var;
        this.e = nx0Var;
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
                gl.d3(new ge(tLObject, this.b, (d51) obj2, (nx0) obj, this.c, tL_error));
                break;
            case 1:
                gl.d3(new vy(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                oc2 oc2Var = (oc2) obj2;
                y57 y57Var = (y57) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    TL_stories.StoryItem storyItem = tL_stories_stories.stories.size() > 0 ? tL_stories_stories.stories.get(0) : null;
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    gl.d3(new jb7((Object) oc2Var, (Object) y57Var, this.c, (Object) storyItem2, (byte) 6));
                    break;
                }
                break;
            case 3:
                gl.d3(new vy(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                gl.d3(new ge((h77) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                break;
            case 5:
                ce7 ce7Var = (ce7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == ce7Var.p2) {
                    ce7Var.o2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs == null || tL_messages_peerDialogs.dialogs.isEmpty()) {
                        gl.d3(new s97(ce7Var, (byte) 29));
                    } else {
                        ce7Var.getMessagesStorage().n1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        ce7Var.getMessagesStorage().e1(tL_messages_dialogs, 2);
                        gl.d3(new jb7((Object) ce7Var, (Object) tL_help_promoData, (Object) tL_messages_peerDialogs, this.c, (byte) 1));
                    }
                    ce7Var.n2 = false;
                    break;
                }
                break;
            case 6:
                gl.d3(new y87(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                gl.d3(new vy(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ fg(h77 h77Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = h77Var;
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
