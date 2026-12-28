// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i32(int i, vq2 vq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = vq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xa7 xa7Var;
        byte b = this.a;
        byte b2 = 14;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                nm.h3(new ll7((p32) obj, tLObject, i, b2));
                break;
            case 1:
                nm.h3(new qv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                nm.h3(new qv6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                nm.h3(new lb5(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                nm.h3(new wz8(obj, (Object) tLObject, i, (byte) 15));
                break;
            case 5:
                c3b c3bVar = (c3b) obj;
                if (tLObject instanceof pcd) {
                    pcd pcdVar = (pcd) tLObject;
                    for (int i2 = 0; i2 < pcdVar.messages.size(); i2++) {
                        TLRPC.Message message = pcdVar.messages.get(i2);
                        if (message != null && message.id == i) {
                            ibc ibcVar = message.action;
                            if ((ibcVar instanceof cec) || (ibcVar instanceof gec)) {
                                xa7Var = new xa7(c3bVar.a, message, false, false);
                                xa7Var.a6();
                                if (xa7Var == null) {
                                    nm.h3(new xna(c3bVar, tLObject, xa7Var, b2));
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
                nm.h3(new wz8(obj, i, (Object) tLObject, (byte) 19));
                break;
            case 7:
                nm.h3(new wz8((Object) tLObject, i, obj, (byte) 24));
                break;
            case 8:
                wdb wdbVar = (wdb) obj;
                if (tLObject instanceof uhd) {
                    ArrayList arrayList = new ArrayList();
                    uhd uhdVar = (uhd) tLObject;
                    for (int i3 = 0; i3 < uhdVar.stories.size(); i3++) {
                        arrayList.add(wdbVar.y(uhdVar.stories.get(i3)));
                    }
                    nm.h3(new yma((Object) wdbVar, (Object) arrayList, (Object) uhdVar, this.b, (byte) 8));
                    break;
                } else {
                    nm.h3(new tdb(wdbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                nm.h3(new ame(obj, i, (Object) tLObject, (byte) 13));
                break;
        }
    }

    public /* synthetic */ i32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
