// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe3 b;

    public /* synthetic */ me3(pe3 pe3Var, byte b) {
        this.a = b;
        this.b = pe3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        pe3 pe3Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                pe3Var.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new me3(pe3Var, b2));
                break;
            default:
                pe3Var.getMessagesController().d3(true);
                break;
        }
    }
}
