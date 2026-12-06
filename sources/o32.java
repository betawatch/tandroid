// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o32(int i, uq2 uq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = uq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        k97 k97Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ul.e3(new wj7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                ul.e3(new vt6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                ul.e3(new vt6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                ul.e3(new ta5(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                ul.e3(new j69(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 5:
                m2b m2bVar = (m2b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                k97Var = new k97(m2bVar.a, message, false, false);
                                k97Var.M5();
                                if (k97Var == null) {
                                    ul.e3(new et9(m2bVar, tLObject, k97Var, (byte) 29));
                                    break;
                                }
                            }
                        }
                    }
                }
                k97Var = null;
                if (k97Var == null) {
                }
                break;
            case 6:
                ul.e3(new j69(obj, i, (Object) tLObject, (byte) 15));
                break;
            case 7:
                ul.e3(new j69((Object) tLObject, i, obj, (byte) 20));
                break;
            case 8:
                odb odbVar = (odb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(odbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    ul.e3(new xla((Object) odbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 7));
                    break;
                } else {
                    ul.e3(new ldb(odbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                ul.e3(new fjc((o4d) obj, i, tLObject, (byte) 7));
                break;
        }
    }

    public /* synthetic */ o32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
