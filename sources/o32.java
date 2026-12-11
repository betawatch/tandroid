// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o32(int i, yq2 yq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = yq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ca7 ca7Var;
        byte b = this.a;
        byte b2 = 9;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                am.f3(new pk7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                am.f3(new ou6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                am.f3(new ou6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                am.f3(new yb5((yq1) obj, tLObject, i, b2));
                break;
            case 4:
                am.f3(new hz8(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                d3b d3bVar = (d3b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                ca7Var = new ca7(d3bVar.a, message, false, false);
                                ca7Var.N5();
                                if (ca7Var == null) {
                                    am.f3(new j0b((Object) d3bVar, (Object) tLObject, (Object) ca7Var, (byte) 2));
                                    break;
                                }
                            }
                        }
                    }
                }
                ca7Var = null;
                if (ca7Var == null) {
                }
                break;
            case 6:
                am.f3(new hz8(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                am.f3(new hz8((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                feb febVar = (feb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(febVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    am.f3(new cka((Object) febVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 9));
                    break;
                } else {
                    am.f3(new ceb(febVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                am.f3(new o1c((z4d) obj, i, tLObject, b2));
                break;
        }
    }

    public /* synthetic */ o32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
