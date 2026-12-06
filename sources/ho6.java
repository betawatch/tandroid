// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho6 implements sd9, td {
    public final /* synthetic */ to6 a;

    public /* synthetic */ ho6(to6 to6Var) {
        this.a = to6Var;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        to6 to6Var = this.a;
        if ((i < to6Var.E || i >= to6Var.F) && (i < to6Var.I || i >= to6Var.J)) {
            return false;
        }
        ((qo6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        to6 to6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = to6Var.getMessagesController().j1(-to6Var.n);
        long j = to6Var.f;
        if (j == to6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = to6Var.getMessagesController().q1(to6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = to6Var.getMessagesController().o1(j);
        }
        to6Var.d0 = true;
        to6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new eo6(to6Var, (byte) 0));
    }
}
