// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn6 implements cc9, md {
    public final /* synthetic */ co6 a;

    public /* synthetic */ qn6(co6 co6Var) {
        this.a = co6Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        co6 co6Var = this.a;
        if ((i < co6Var.E || i >= co6Var.F) && (i < co6Var.I || i >= co6Var.J)) {
            return false;
        }
        ((zn6) view).y.callOnClick();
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
        co6 co6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = co6Var.getMessagesController().j1(-co6Var.n);
        long j = co6Var.f;
        if (j == co6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = co6Var.getMessagesController().q1(co6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = co6Var.getMessagesController().o1(j);
        }
        co6Var.d0 = true;
        co6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new nn6(co6Var, (byte) 0));
    }
}
