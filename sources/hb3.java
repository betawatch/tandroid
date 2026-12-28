// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb3 b;

    public /* synthetic */ hb3(kb3 kb3Var, byte b) {
        this.a = b;
        this.b = kb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        kb3 kb3Var = this.b;
        switch (b) {
            case 0:
                tud tudVar = new tud();
                tudVar.suggestion = "VALIDATE_PASSWORD";
                tudVar.peer = new x5c();
                kb3Var.getConnectionsManager().sendRequest(tudVar, new hb3(kb3Var, b2));
                break;
            default:
                kb3Var.getMessagesController().e3(true);
                break;
        }
    }
}
