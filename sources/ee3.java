// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he3 b;

    public /* synthetic */ ee3(he3 he3Var, byte b) {
        this.a = b;
        this.b = he3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                q2d q2dVar = new q2d();
                q2dVar.suggestion = "VALIDATE_PASSWORD";
                q2dVar.peer = new TLRPC.TL_inputPeerEmpty();
                he3Var.getConnectionsManager().sendRequest(q2dVar, new ee3(he3Var, b2));
                break;
            default:
                he3Var.getMessagesController().e3(true);
                break;
        }
    }
}
