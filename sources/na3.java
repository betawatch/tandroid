// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa3 b;

    public /* synthetic */ na3(qa3 qa3Var, byte b) {
        this.a = b;
        this.b = qa3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        qa3 qa3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                qa3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new na3(qa3Var, b2));
                break;
            default:
                qa3Var.getMessagesController().a3(true);
                break;
        }
    }
}
