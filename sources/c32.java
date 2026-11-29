// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c32(int i, fq2 fq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = fq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        s67 s67Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                hm.c3(new eh7((k32) obj, tLObject, i, b2));
                break;
            case 1:
                hm.c3(new er6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                hm.c3(new er6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                hm.c3(new d85(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                hm.c3(new p59(obj, (Object) tLObject, i, (byte) 10));
                break;
            case 5:
                sxa sxaVar = (sxa) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                s67Var = new s67(sxaVar.a, message, false, false);
                                s67Var.K5();
                                if (s67Var == null) {
                                    hm.c3(new cu9((Object) sxaVar, (Object) tLObject, (Object) s67Var, (byte) 21));
                                    break;
                                }
                            }
                        }
                    }
                }
                s67Var = null;
                if (s67Var == null) {
                }
                break;
            case 6:
                hm.c3(new p59((e0b) obj, i, tLObject, b2));
                break;
            case 7:
                hm.c3(new p59((Object) tLObject, i, obj, (byte) 19));
                break;
            case 8:
                s8b s8bVar = (s8b) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(s8bVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    hm.c3(new yha((Object) s8bVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 6));
                    break;
                } else {
                    hm.c3(new p8b(s8bVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                hm.c3(new qsc(obj, i, (Object) tLObject, (byte) 6));
                break;
        }
    }

    public /* synthetic */ c32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
