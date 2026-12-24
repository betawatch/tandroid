// default package

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_deleteRevokedExportedChatInvites;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx6 implements ko9, we {
    public final /* synthetic */ qx6 a;

    public /* synthetic */ dx6(qx6 qx6Var) {
        this.a = qx6Var;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        qx6 qx6Var = this.a;
        if ((i < qx6Var.H || i >= qx6Var.I) && (i < qx6Var.L || i >= qx6Var.M)) {
            return false;
        }
        ((nx6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        TLMethod_messages_deleteRevokedExportedChatInvites tLMethod_messages_deleteRevokedExportedChatInvites = new TLMethod_messages_deleteRevokedExportedChatInvites();
        qx6 qx6Var = this.a;
        tLMethod_messages_deleteRevokedExportedChatInvites.peer = qx6Var.getMessagesController().m1(-qx6Var.n);
        long j = qx6Var.f;
        if (j == qx6Var.getUserConfig().e()) {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = qx6Var.getMessagesController().t1(qx6Var.getUserConfig().f());
        } else {
            tLMethod_messages_deleteRevokedExportedChatInvites.admin_id = qx6Var.getMessagesController().r1(j);
        }
        qx6Var.g0 = true;
        qx6Var.getConnectionsManager().sendRequest(tLMethod_messages_deleteRevokedExportedChatInvites, new ax6(qx6Var, (byte) 0));
    }
}
