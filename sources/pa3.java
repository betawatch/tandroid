// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa3 b;

    public /* synthetic */ pa3(sa3 sa3Var, byte b) {
        this.a = b;
        this.b = sa3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        sa3 sa3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                sa3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new pa3(sa3Var, b2));
                break;
            default:
                sa3Var.getMessagesController().b3(true);
                break;
        }
    }
}
