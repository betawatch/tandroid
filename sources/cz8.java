// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ez8 b;

    public /* synthetic */ cz8(ez8 ez8Var, byte b) {
        this.a = b;
        this.b = ez8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        ez8 ez8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ez8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new cz8(ez8Var, b2));
                break;
            default:
                ez8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
