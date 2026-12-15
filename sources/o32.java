// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xa7 xa7Var;
        byte b = this.a;
        byte b2 = 9;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bm.f3(new ml7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                bm.f3(new jv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                bm.f3(new jv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                bm.f3(new tc5((wq1) obj, tLObject, i, b2));
                break;
            case 4:
                bm.f3(new i09(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                p4b p4bVar = (p4b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                xa7Var = new xa7(p4bVar.a, message, false, false);
                                xa7Var.P5();
                                if (xa7Var == null) {
                                    bm.f3(new gza((Object) p4bVar, (Object) tLObject, (Object) xa7Var, (byte) 4));
                                    break;
                                }
                            }
                        }
                    }
                }
                xa7Var = null;
                if (xa7Var == null) {
                }
                break;
            case 6:
                bm.f3(new i09(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                bm.f3(new i09((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                rfb rfbVar = (rfb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(rfbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    bm.f3(new mla((Object) rfbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 9));
                    break;
                } else {
                    bm.f3(new ofb(rfbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                bm.f3(new g3c((s6d) obj, i, tLObject, b2));
                break;
        }
    }

    public /* synthetic */ o32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
