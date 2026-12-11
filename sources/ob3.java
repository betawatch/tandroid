// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb3 b;

    public /* synthetic */ ob3(rb3 rb3Var, byte b) {
        this.a = b;
        this.b = rb3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        rb3 rb3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                rb3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ob3(rb3Var, b2));
                break;
            default:
                rb3Var.getMessagesController().a3(true);
                break;
        }
    }
}
