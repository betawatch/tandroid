// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o32(int i, kr2 kr2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = kr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        db7 db7Var;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 10;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bm.f3(new sl7((w32) obj, tLObject, i, b2));
                break;
            case 1:
                bm.f3(new pv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                bm.f3(new pv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                bm.f3(new yc5((wq1) obj, tLObject, i, b3));
                break;
            case 4:
                bm.f3(new ly8((fsa) obj, tLObject, i, b2));
                break;
            case 5:
                v4b v4bVar = (v4b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                db7Var = new db7(v4bVar.a, message, false, false);
                                db7Var.P5();
                                if (db7Var == null) {
                                    bm.f3(new mza((Object) v4bVar, (Object) tLObject, (Object) db7Var, (byte) 4));
                                    break;
                                }
                            }
                        }
                    }
                }
                db7Var = null;
                if (db7Var == null) {
                }
                break;
            case 6:
                bm.f3(new ly8(obj, i, (Object) tLObject, (byte) 18));
                break;
            case 7:
                bm.f3(new ly8((Object) tLObject, i, obj, (byte) 23));
                break;
            case 8:
                xfb xfbVar = (xfb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(xfbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    bm.f3(new sla((Object) xfbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 9));
                    break;
                } else {
                    bm.f3(new ufb(xfbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                bm.f3(new o2c((g7d) obj, i, tLObject, b3));
                break;
        }
    }

    public /* synthetic */ o32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
