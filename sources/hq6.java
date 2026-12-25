// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq6 b;

    public /* synthetic */ hq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    pq6Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    pq6Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    pq6Var.getClass();
                    break;
                } else {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq6Var.getMessagesController().c4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
        }
    }
}
