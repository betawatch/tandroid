// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j32(int i, wq2 wq2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = wq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        dc7 dc7Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                nm.h3(new qm7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                nm.h3(new ww6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                nm.h3(new ww6(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                nm.h3(new nb5(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                nm.h3(new n19(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                v4b v4bVar = (v4b) obj;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    for (int i2 = 0; i2 < ifdVar.messages.size(); i2++) {
                        TLRPC.Message message = ifdVar.messages.get(i2);
                        if (message != null && message.id == i) {
                            aec aecVar = message.action;
                            if ((aecVar instanceof ugc) || (aecVar instanceof ygc)) {
                                dc7Var = new dc7(v4bVar.a, message, false, false);
                                dc7Var.b6();
                                if (dc7Var == null) {
                                    nm.h3(new uka((Object) v4bVar, (Object) tLObject, (Object) dc7Var, (byte) 16));
                                    break;
                                }
                            }
                        }
                    }
                }
                dc7Var = null;
                if (dc7Var == null) {
                }
                break;
            case 6:
                nm.h3(new n19(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                nm.h3(new n19((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                pfb pfbVar = (pfb) obj;
                if (tLObject instanceof okd) {
                    ArrayList arrayList = new ArrayList();
                    okd okdVar = (okd) tLObject;
                    for (int i3 = 0; i3 < okdVar.stories.size(); i3++) {
                        arrayList.add(pfbVar.y(okdVar.stories.get(i3)));
                    }
                    nm.h3(new xma(pfbVar, arrayList, okdVar, i));
                    break;
                } else {
                    nm.h3(new mfb(pfbVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, tL_error);
                break;
            default:
                nm.h3(new mre(obj, i, (Object) tLObject, (byte) 12));
                break;
        }
    }

    public /* synthetic */ j32(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
