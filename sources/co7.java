// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo7 b;

    public /* synthetic */ co7(qo7 qo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new vn7(qo7Var, tLObject, (byte) 3));
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    qo7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
