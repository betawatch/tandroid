// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rf7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj2;
                ee7 ee7Var = (ee7) obj;
                if (tL_error == null) {
                    ebd ebdVar = (ebd) tLObject;
                    gj7Var.a4(ebdVar, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (ee7Var != null && ebdVar.dialogs.isEmpty()) {
                        nm.h3(ee7Var);
                        break;
                    }
                }
                break;
            case 1:
                tpa tpaVar = (tpa) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    for (int i = 0; i < pcdVar.messages.size(); i++) {
                        TLRPC.Message message = pcdVar.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || message.id <= i2) {
                            arrayList.add(new xa7(tpaVar.w.k1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                nm.h3(new yma((Object) tpaVar, this.c, (Object) arrayList, (Object) str, (byte) 4));
                break;
            default:
                nm.h3(new y01(tLObject, (jl9) obj2, this.b, this.c, (String) obj));
                break;
        }
    }
}
