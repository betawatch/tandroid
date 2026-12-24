// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h32(int i, ir2 ir2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ir2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fc7 fc7Var;
        byte b = this.a;
        byte b2 = 13;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bm.g3(new um7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                bm.g3(new rw6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                bm.g3(new rw6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                bm.g3(new ga5(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                bm.g3(new b29((wta) obj, tLObject, i, b2));
                break;
            case 5:
                o6b o6bVar = (o6b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                fc7Var = new fc7(o6bVar.a, message, false, false);
                                fc7Var.X5();
                                if (fc7Var == null) {
                                    bm.g3(new dra(o6bVar, tLObject, fc7Var, b2));
                                    break;
                                }
                            }
                        }
                    }
                }
                fc7Var = null;
                if (fc7Var == null) {
                }
                break;
            case 6:
                bm.g3(new b29(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                bm.g3(new b29((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                rhb rhbVar = (rhb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(rhbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    bm.g3(new aqa((Object) rhbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 8));
                    break;
                } else {
                    bm.g3(new ohb(rhbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                bm.g3(new h6c(obj, i, (Object) tLObject, (byte) 10));
                break;
        }
    }

    public /* synthetic */ h32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
