// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb3 b;

    public /* synthetic */ hb3(kb3 kb3Var, byte b) {
        this.a = b;
        this.b = kb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        kb3 kb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                kb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new hb3(kb3Var, b2));
                break;
            default:
                kb3Var.getMessagesController().a3(true);
                break;
        }
    }
}
