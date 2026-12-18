// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv6 implements rm9, wd {
    public final /* synthetic */ fw6 a;

    public /* synthetic */ tv6(fw6 fw6Var) {
        this.a = fw6Var;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        fw6 fw6Var = this.a;
        if ((i < fw6Var.H || i >= fw6Var.I) && (i < fw6Var.L || i >= fw6Var.M)) {
            return false;
        }
        ((cw6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        fw6 fw6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = fw6Var.getMessagesController().j1(-fw6Var.n);
        long j = fw6Var.f;
        if (j == fw6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = fw6Var.getMessagesController().q1(fw6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = fw6Var.getMessagesController().o1(j);
        }
        fw6Var.g0 = true;
        fw6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new qv6(fw6Var, (byte) 0));
    }
}
