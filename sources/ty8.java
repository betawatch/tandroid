// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy8 b;

    public /* synthetic */ ty8(vy8 vy8Var, byte b) {
        this.a = b;
        this.b = vy8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        vy8 vy8Var = this.b;
        switch (b) {
            case 0:
                tud tudVar = new tud();
                tudVar.suggestion = "VALIDATE_PASSWORD";
                tudVar.peer = new x5c();
                vy8Var.c.getConnectionsManager().sendRequest(tudVar, new ty8(vy8Var, b2));
                break;
            default:
                vy8Var.c.getMessagesController().e3(true);
                break;
        }
    }
}
