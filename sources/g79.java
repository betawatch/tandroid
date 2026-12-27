// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g79 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i79 b;

    public /* synthetic */ g79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                q2d q2dVar = new q2d();
                q2dVar.suggestion = "VALIDATE_PASSWORD";
                q2dVar.peer = new TLRPC.TL_inputPeerEmpty();
                i79Var.c.getConnectionsManager().sendRequest(q2dVar, new g79(i79Var, b2));
                break;
            default:
                i79Var.c.getMessagesController().e3(true);
                break;
        }
    }
}
