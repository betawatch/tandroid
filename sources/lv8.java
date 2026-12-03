// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv8 b;

    public /* synthetic */ lv8(nv8 nv8Var, byte b) {
        this.a = b;
        this.b = nv8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        nv8 nv8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                nv8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new lv8(nv8Var, b2));
                break;
            default:
                nv8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
