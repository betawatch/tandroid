// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn6 implements cc9, nd {
    public final /* synthetic */ do6 a;

    public /* synthetic */ rn6(do6 do6Var) {
        this.a = do6Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        do6 do6Var = this.a;
        if ((i < do6Var.E || i >= do6Var.F) && (i < do6Var.I || i >= do6Var.J)) {
            return false;
        }
        ((ao6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        do6 do6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = do6Var.getMessagesController().j1(-do6Var.n);
        long j = do6Var.f;
        if (j == do6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = do6Var.getMessagesController().q1(do6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = do6Var.getMessagesController().o1(j);
        }
        do6Var.d0 = true;
        do6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new on6(do6Var, (byte) 0));
    }
}
