// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g22 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g22(int i, jp2 jp2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = jp2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        a77 a77Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                hl.d3(new lh7((o22) obj, tLObject, i, b2));
                break;
            case 1:
                hl.d3(new nr6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                hl.d3(new nr6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                hl.d3(new m85(obj, (Object) tLObject, i, (byte) 9));
                break;
            case 4:
                hl.d3(new o69(obj, (Object) tLObject, i, (byte) 10));
                break;
            case 5:
                sya syaVar = (sya) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                a77Var = new a77(syaVar.a, message, false, false);
                                a77Var.K5();
                                if (a77Var == null) {
                                    hl.d3(new oq9((Object) syaVar, (Object) tLObject, (Object) a77Var, (byte) 27));
                                    break;
                                }
                            }
                        }
                    }
                }
                a77Var = null;
                if (a77Var == null) {
                }
                break;
            case 6:
                hl.d3(new o69((e1b) obj, i, tLObject, b2));
                break;
            case 7:
                hl.d3(new o69((Object) tLObject, i, obj, (byte) 19));
                break;
            case 8:
                s9b s9bVar = (s9b) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(s9bVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    hl.d3(new lja((Object) s9bVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 5));
                    break;
                } else {
                    hl.d3(new p9b(s9bVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                hl.d3(new rtc(obj, i, (Object) tLObject, (byte) 6));
                break;
        }
    }

    public /* synthetic */ g22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
