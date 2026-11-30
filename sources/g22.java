// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g22 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g22(int i, ip2 ip2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ip2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        y57 y57Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gl.d3(new ig7((o22) obj, tLObject, i, b2));
                break;
            case 1:
                gl.d3(new kq6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                gl.d3(new kq6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                gl.d3(new i75(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                gl.d3(new i59(obj, (Object) tLObject, i, (byte) 10));
                break;
            case 5:
                kxa kxaVar = (kxa) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                y57Var = new y57(kxaVar.a, message, false, false);
                                y57Var.K5();
                                if (y57Var == null) {
                                    gl.d3(new hp9((Object) kxaVar, (Object) tLObject, (Object) y57Var, (byte) 27));
                                    break;
                                }
                            }
                        }
                    }
                }
                y57Var = null;
                if (y57Var == null) {
                }
                break;
            case 6:
                gl.d3(new i59((wza) obj, i, tLObject, b2));
                break;
            case 7:
                gl.d3(new i59((Object) tLObject, i, obj, (byte) 19));
                break;
            case 8:
                l8b l8bVar = (l8b) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(l8bVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    gl.d3(new fia((Object) l8bVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 5));
                    break;
                } else {
                    gl.d3(new i8b(l8bVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                gl.d3(new gsc(obj, i, (Object) tLObject, (byte) 6));
                break;
        }
    }

    public /* synthetic */ g22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
