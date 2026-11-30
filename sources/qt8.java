// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st8 b;

    public /* synthetic */ qt8(st8 st8Var, byte b) {
        this.a = b;
        this.b = st8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        st8 st8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                st8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new qt8(st8Var, b2));
                break;
            default:
                st8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
