// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f52(int i, jt2 jt2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = jt2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hh7 hh7Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                an.h3(new bs7((m52) obj, tLObject, i, b2));
                break;
            case 1:
                an.h3(new z17(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                an.h3(new z17(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                an.h3(new nf5(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                an.h3(new q79(obj, (Object) tLObject, i, (byte) 15));
                break;
            case 5:
                hdb hdbVar = (hdb) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                hh7Var = new hh7(hdbVar.a, message, false, false);
                                hh7Var.Z5();
                                if (hh7Var == null) {
                                    an.h3(new hxa(hdbVar, tLObject, hh7Var, b2));
                                    break;
                                }
                            }
                        }
                    }
                }
                hh7Var = null;
                if (hh7Var == null) {
                }
                break;
            case 6:
                an.h3(new q79(obj, i, (Object) tLObject, (byte) 19));
                break;
            case 7:
                an.h3(new q79((Object) tLObject, i, obj, (byte) 24));
                break;
            case 8:
                gob gobVar = (gob) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(gobVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    an.h3(new iwa((Object) gobVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 8));
                    break;
                } else {
                    an.h3(new dob(gobVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                an.h3(new ktd(obj, i, (Object) tLObject, (byte) 13));
                break;
        }
    }

    public /* synthetic */ f52(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
