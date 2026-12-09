// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb3 b;

    public /* synthetic */ qb3(tb3 tb3Var, byte b) {
        this.a = b;
        this.b = tb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        tb3 tb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                tb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new qb3(tb3Var, b2));
                break;
            default:
                tb3Var.getMessagesController().a3(true);
                break;
        }
    }
}
