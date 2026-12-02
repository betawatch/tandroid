// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ug2 implements xg2 {
    public final /* synthetic */ eh2 a;

    public ug2(eh2 eh2Var) {
        this.a = eh2Var;
    }

    @Override // xg2
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override // xg2
    public final void b(long j) {
        eh2 eh2Var = this.a;
        fg7 messagesController = eh2Var.getMessagesController();
        ArrayList arrayList = eh2Var.F;
        fl6 fl6Var = eh2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            gl.e3(new kb2(this, X1, (byte) 15), 200L);
        }
        if (fl6Var.f(j) == null) {
            yg2 A0 = eh2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = eh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = dgc.h(eh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            fl6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new sa((byte) 26));
            eh2Var.D0(A0);
        }
    }

    @Override // xg2
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            eh2 eh2Var = this.a;
            fl6 fl6Var = eh2Var.K;
            ArrayList arrayList = eh2Var.F;
            if (fl6Var.f(j) == null) {
                yg2 A0 = eh2Var.A0();
                arrayList.add(tLObject);
                eh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new sa((byte) 26));
                eh2Var.D0(A0);
            }
        }
    }

    @Override // xg2
    public final void d(long j) {
    }
}
