// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz8 b;

    public /* synthetic */ bz8(dz8 dz8Var, byte b) {
        this.a = b;
        this.b = dz8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        dz8 dz8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                dz8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new bz8(dz8Var, b2));
                break;
            default:
                dz8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
