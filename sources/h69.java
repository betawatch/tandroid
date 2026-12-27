// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h69 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j69 b;

    public /* synthetic */ h69(j69 j69Var, byte b) {
        this.a = b;
        this.b = j69Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        j69 j69Var = this.b;
        switch (b) {
            case 0:
                i1d i1dVar = new i1d();
                i1dVar.suggestion = "VALIDATE_PASSWORD";
                i1dVar.peer = new TLRPC.TL_inputPeerEmpty();
                j69Var.c.getConnectionsManager().sendRequest(i1dVar, new h69(j69Var, b2));
                break;
            default:
                j69Var.c.getMessagesController().e3(true);
                break;
        }
    }
}
