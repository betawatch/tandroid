// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g52 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g52(int i, kt2 kt2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = kt2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        vh7 vh7Var;
        byte b = this.a;
        byte b2 = 15;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                an.h3(new ps7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                an.h3(new n27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                an.h3(new n27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                an.h3(new pf5(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                an.h3(new p89((e1b) obj, tLObject, i, b2));
                break;
            case 5:
                geb gebVar = (geb) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                vh7Var = new vh7(gebVar.a, message, false, false);
                                vh7Var.Z5();
                                if (vh7Var == null) {
                                    an.h3(new kta(gebVar, tLObject, vh7Var, b2));
                                    break;
                                }
                            }
                        }
                    }
                }
                vh7Var = null;
                if (vh7Var == null) {
                }
                break;
            case 6:
                an.h3(new p89(obj, i, (Object) tLObject, (byte) 19));
                break;
            case 7:
                an.h3(new p89((Object) tLObject, i, obj, (byte) 24));
                break;
            case 8:
                fpb fpbVar = (fpb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(fpbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    an.h3(new ixa((Object) fpbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 8));
                    break;
                } else {
                    an.h3(new cpb(fpbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                an.h3(new uud(obj, i, (Object) tLObject, (byte) 13));
                break;
        }
    }

    public /* synthetic */ g52(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
