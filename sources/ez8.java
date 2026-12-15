// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz8 b;

    public /* synthetic */ ez8(gz8 gz8Var, byte b) {
        this.a = b;
        this.b = gz8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        gz8 gz8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                gz8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ez8(gz8Var, b2));
                break;
            default:
                gz8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
