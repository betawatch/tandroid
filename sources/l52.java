// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l52 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l52(int i, qt2 qt2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qt2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        qh7 qh7Var;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 11;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cn.g3(new gs7((s52) obj, tLObject, i, b2));
                break;
            case 1:
                cn.g3(new g27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                cn.g3(new g27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                cn.g3(new tf5((qs1) obj, tLObject, i, b3));
                break;
            case 4:
                cn.g3(new v79(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                ndb ndbVar = (ndb) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                qh7Var = new qh7(ndbVar.a, message, false, false);
                                qh7Var.Z5();
                                if (qh7Var == null) {
                                    cn.g3(new pxa(ndbVar, tLObject, qh7Var, b2));
                                    break;
                                }
                            }
                        }
                    }
                }
                qh7Var = null;
                if (qh7Var == null) {
                }
                break;
            case 6:
                cn.g3(new v79(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                cn.g3(new v79((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                nob nobVar = (nob) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(nobVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    cn.g3(new qwa((Object) nobVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 8));
                    break;
                } else {
                    cn.g3(new kob(nobVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                cn.g3(new vcc((tid) obj, i, tLObject, b3));
                break;
        }
    }

    public /* synthetic */ l52(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
