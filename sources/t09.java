// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t09 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v09 b;

    public /* synthetic */ t09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                v09Var.c.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new t09(v09Var, b2));
                break;
            default:
                v09Var.c.getMessagesController().b3(true);
                break;
        }
    }
}
