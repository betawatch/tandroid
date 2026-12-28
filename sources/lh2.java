// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lh2 implements nh2 {
    public final /* synthetic */ uh2 a;

    public lh2(uh2 uh2Var) {
        this.a = uh2Var;
    }

    @Override // nh2
    public final void a(qzc qzcVar) {
        this.a.E0(qzcVar);
    }

    @Override // nh2
    public final void b(long j) {
        uh2 uh2Var = this.a;
        gj7 messagesController = uh2Var.getMessagesController();
        ArrayList arrayList = uh2Var.I;
        xo6 xo6Var = uh2Var.N;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            nm.i3(new zb2(this, b2, (byte) 16), 200L);
        }
        if (xo6Var.f(j) == null) {
            oh2 I0 = uh2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            tic ticVar = new tic();
            tL_channelParticipantAdmin.peer = ticVar;
            ticVar.user_id = b2.id;
            tL_channelParticipantAdmin.date = uh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = b6f.h(uh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            xo6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ua((byte) 26));
            uh2Var.L0(I0);
        }
    }

    @Override // nh2
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            uh2 uh2Var = this.a;
            xo6 xo6Var = uh2Var.N;
            ArrayList arrayList = uh2Var.I;
            if (xo6Var.f(j) == null) {
                oh2 I0 = uh2Var.I0();
                arrayList.add(tLObject);
                uh2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new ua((byte) 26));
                uh2Var.L0(I0);
            }
        }
    }

    @Override // nh2
    public final void d(long j) {
    }
}
