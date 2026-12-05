// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw8 b;

    public /* synthetic */ sw8(uw8 uw8Var, byte b) {
        this.a = b;
        this.b = uw8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        uw8 uw8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                uw8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new sw8(uw8Var, b2));
                break;
            default:
                uw8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
