// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n52(int i, st2 st2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = st2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fi7 fi7Var;
        byte b = this.a;
        byte b2 = 11;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cn.g3(new us7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                cn.g3(new u27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                cn.g3(new u27(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                cn.g3(new xf5((ss1) obj, tLObject, i, b2));
                break;
            case 4:
                cn.g3(new s89(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                meb mebVar = (meb) obj;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                        TLRPC.Message message = messages_messages.messages.get(i2);
                        if (message != null && message.id == i) {
                            TLRPC.MessageAction messageAction = message.action;
                            if ((messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                                fi7Var = new fi7(mebVar.a, message, false, false);
                                fi7Var.Z5();
                                if (fi7Var == null) {
                                    cn.g3(new sta((Object) mebVar, (Object) tLObject, (Object) fi7Var, (byte) 15));
                                    break;
                                }
                            }
                        }
                    }
                }
                fi7Var = null;
                if (fi7Var == null) {
                }
                break;
            case 6:
                cn.g3(new s89(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                cn.g3(new s89((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                mpb mpbVar = (mpb) obj;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    ArrayList arrayList = new ArrayList();
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                        arrayList.add(mpbVar.y(tL_stories_stories.stories.get(i3)));
                    }
                    cn.g3(new qxa((Object) mpbVar, (Object) arrayList, (Object) tL_stories_stories, this.b, (byte) 8));
                    break;
                } else {
                    cn.g3(new jpb(mpbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                cn.g3(new fec((ckd) obj, i, tLObject, b2));
                break;
        }
    }

    public /* synthetic */ n52(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
