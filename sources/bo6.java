// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo6 implements jd9, nd {
    public final /* synthetic */ no6 a;

    public /* synthetic */ bo6(no6 no6Var) {
        this.a = no6Var;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        no6 no6Var = this.a;
        if ((i < no6Var.E || i >= no6Var.F) && (i < no6Var.I || i >= no6Var.J)) {
            return false;
        }
        ((ko6) view).y.callOnClick();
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
        no6 no6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = no6Var.getMessagesController().j1(-no6Var.n);
        long j = no6Var.f;
        if (j == no6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = no6Var.getMessagesController().q1(no6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = no6Var.getMessagesController().o1(j);
        }
        no6Var.d0 = true;
        no6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new yn6(no6Var, (byte) 0));
    }
}
