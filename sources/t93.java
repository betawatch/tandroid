// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t93 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w93 b;

    public /* synthetic */ t93(w93 w93Var, byte b) {
        this.a = b;
        this.b = w93Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        w93 w93Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                w93Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new t93(w93Var, b2));
                break;
            default:
                w93Var.getMessagesController().a3(true);
                break;
        }
    }
}
