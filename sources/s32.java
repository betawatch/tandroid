// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(int i, zq2 zq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = zq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pa7 pa7Var;
        byte b = this.a;
        byte b2 = 9;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bm.f3(new cl7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                bm.f3(new av6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                bm.f3(new av6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                bm.f3(new yb5((ar1) obj, tLObject, i, b2));
                break;
            case 4:
                bm.f3(new qz8(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                h3b h3bVar = (h3b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                pa7Var = new pa7(h3bVar.a, message, false, false);
                                pa7Var.M5();
                                if (pa7Var == null) {
                                    bm.f3(new zt9(h3bVar, tLObject, pa7Var, (byte) 29));
                                    break;
                                }
                            }
                        }
                    }
                }
                pa7Var = null;
                if (pa7Var == null) {
                }
                break;
            case 6:
                bm.f3(new qz8(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                bm.f3(new qz8((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                keb kebVar = (keb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(kebVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    bm.f3(new wka(kebVar, arrayList, tL_stories_stories, i));
                    break;
                } else {
                    bm.f3(new heb(kebVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                bm.f3(new u1c((j5d) obj, i, tLObject, b2));
                break;
        }
    }

    public /* synthetic */ s32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
