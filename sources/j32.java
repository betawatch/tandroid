// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j32(int i, pq2 pq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = pq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        t87 t87Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ol.d3(new fj7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                ol.d3(new et6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                ol.d3(new et6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                ol.d3(new ea5(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                ol.d3(new q49(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 5:
                q0b q0bVar = (q0b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                t87Var = new t87(q0bVar.a, message, false, false);
                                t87Var.L5();
                                if (t87Var == null) {
                                    ol.d3(new is9((Object) q0bVar, (Object) tLObject, (Object) t87Var, (byte) 27));
                                    break;
                                }
                            }
                        }
                    }
                }
                t87Var = null;
                if (t87Var == null) {
                }
                break;
            case 6:
                ol.d3(new q49(obj, i, (Object) tLObject, (byte) 15));
                break;
            case 7:
                ol.d3(new q49((Object) tLObject, i, obj, (byte) 20));
                break;
            case 8:
                qbb qbbVar = (qbb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(qbbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    ol.d3(new tka((Object) qbbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 6));
                    break;
                } else {
                    ol.d3(new nbb(qbbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                ol.d3(new jhc((s2d) obj, i, tLObject, (byte) 7));
                break;
        }
    }

    public /* synthetic */ j32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
