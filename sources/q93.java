// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q93 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t93 b;

    public /* synthetic */ q93(t93 t93Var, byte b) {
        this.a = b;
        this.b = t93Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        t93 t93Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                t93Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new q93(t93Var, b2));
                break;
            default:
                t93Var.getMessagesController().a3(true);
                break;
        }
    }
}
