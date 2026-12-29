// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m09 b;

    public /* synthetic */ k09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                oxd oxdVar = new oxd();
                oxdVar.suggestion = "VALIDATE_PASSWORD";
                oxdVar.peer = new o8c();
                m09Var.c.getConnectionsManager().sendRequest(oxdVar, new k09(m09Var, b2));
                break;
            default:
                m09Var.c.getMessagesController().c3(true);
                break;
        }
    }
}
