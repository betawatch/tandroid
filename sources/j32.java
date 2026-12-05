// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j32(int i, qq2 qq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        e97 e97Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                pl.e3(new qj7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                pl.e3(new pt6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                pl.e3(new pt6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                pl.e3(new na5(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                pl.e3(new a69(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 5:
                d2b d2bVar = (d2b) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                e97Var = new e97(d2bVar.a, message, false, false);
                                e97Var.M5();
                                if (e97Var == null) {
                                    pl.e3(new ts9(d2bVar, tLObject, e97Var, (byte) 29));
                                    break;
                                }
                            }
                        }
                    }
                }
                e97Var = null;
                if (e97Var == null) {
                }
                break;
            case 6:
                pl.e3(new a69(obj, i, (Object) tLObject, (byte) 15));
                break;
            case 7:
                pl.e3(new a69((Object) tLObject, i, obj, (byte) 20));
                break;
            case 8:
                fdb fdbVar = (fdb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(fdbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    pl.e3(new ama((Object) fdbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 6));
                    break;
                } else {
                    pl.e3(new cdb(fdbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                pl.e3(new yic((h4d) obj, i, tLObject, (byte) 7));
                break;
        }
    }

    public /* synthetic */ j32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
