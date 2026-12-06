// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob3 b;

    public /* synthetic */ lb3(ob3 ob3Var, byte b) {
        this.a = b;
        this.b = ob3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        ob3 ob3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ob3Var.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new lb3(ob3Var, b2));
                break;
            default:
                ob3Var.getMessagesController().a3(true);
                break;
        }
    }
}
