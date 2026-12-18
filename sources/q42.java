// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q42 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q42(int i, ps2 ps2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ps2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ug7 ug7Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cm.f3(new ir7((x42) obj, tLObject, i, b2));
                break;
            case 1:
                cm.f3(new i17(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                cm.f3(new i17(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                cm.f3(new rh5(obj, (Object) tLObject, i, (byte) 10));
                break;
            case 4:
                cm.f3(new e59((yza) obj, tLObject, i, b2));
                break;
            case 5:
                pcb pcbVar = (pcb) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                ug7Var = new ug7(pcbVar.a, message, false, false);
                                ug7Var.S5();
                                if (ug7Var == null) {
                                    cm.f3(new eza((Object) pcbVar, (Object) tLObject, (Object) ug7Var, (byte) 7));
                                    break;
                                }
                            }
                        }
                    }
                }
                ug7Var = null;
                if (ug7Var == null) {
                }
                break;
            case 6:
                cm.f3(new e59(obj, i, (Object) tLObject, (byte) 18));
                break;
            case 7:
                cm.f3(new e59((Object) tLObject, i, obj, (byte) 23));
                break;
            case 8:
                onb onbVar = (onb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(onbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    cm.f3(new qta((Object) onbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 9));
                    break;
                } else {
                    cm.f3(new lnb(onbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                cm.f3(new xac(obj, i, (Object) tLObject, (byte) 11));
                break;
        }
    }

    public /* synthetic */ q42(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
