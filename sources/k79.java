// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k79 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m79 b;

    public /* synthetic */ k79(m79 m79Var, byte b) {
        this.a = b;
        this.b = m79Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        m79 m79Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                m79Var.c.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new k79(m79Var, b2));
                break;
            default:
                m79Var.c.getMessagesController().d3(true);
                break;
        }
    }
}
