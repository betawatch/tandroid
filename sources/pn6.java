// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn6 implements bc9, md {
    public final /* synthetic */ bo6 a;

    public /* synthetic */ pn6(bo6 bo6Var) {
        this.a = bo6Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        bo6 bo6Var = this.a;
        if ((i < bo6Var.E || i >= bo6Var.F) && (i < bo6Var.I || i >= bo6Var.J)) {
            return false;
        }
        ((yn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        bo6 bo6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = bo6Var.getMessagesController().j1(-bo6Var.n);
        long j = bo6Var.f;
        if (j == bo6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = bo6Var.getMessagesController().q1(bo6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = bo6Var.getMessagesController().o1(j);
        }
        bo6Var.d0 = true;
        bo6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new mn6(bo6Var, (byte) 0));
    }
}
