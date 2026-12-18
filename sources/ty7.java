// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;

    public /* synthetic */ ty7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new dq7(pz7Var, tLObject, (byte) 20));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    pz7Var.getClass();
                    break;
                } else {
                    pz7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
