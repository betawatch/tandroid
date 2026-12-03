// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb3 b;

    public /* synthetic */ gb3(jb3 jb3Var, byte b) {
        this.a = b;
        this.b = jb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        jb3 jb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                jb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new gb3(jb3Var, b2));
                break;
            default:
                jb3Var.getMessagesController().Z2(true);
                break;
        }
    }
}
