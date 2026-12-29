// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb3 b;

    public /* synthetic */ ib3(lb3 lb3Var, byte b) {
        this.a = b;
        this.b = lb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        lb3 lb3Var = this.b;
        switch (b) {
            case 0:
                oxd oxdVar = new oxd();
                oxdVar.suggestion = "VALIDATE_PASSWORD";
                oxdVar.peer = new o8c();
                lb3Var.getConnectionsManager().sendRequest(oxdVar, new ib3(lb3Var, b2));
                break;
            default:
                lb3Var.getMessagesController().c3(true);
                break;
        }
    }
}
