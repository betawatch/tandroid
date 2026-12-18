// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bj2 implements fj2 {
    public final /* synthetic */ mj2 a;

    public bj2(mj2 mj2Var) {
        this.a = mj2Var;
    }

    @Override // fj2
    public final void c(long j, TLObject tLObject) {
        mj2 mj2Var = this.a;
        cu6 cu6Var = mj2Var.N;
        ArrayList arrayList = mj2Var.I;
        if (cu6Var.f(j) == null) {
            gj2 I0 = mj2Var.I0();
            arrayList.add(tLObject);
            mj2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new si2(mj2Var, mj2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            mj2Var.L0(I0);
        }
    }

    @Override // fj2
    public final void d(long j) {
        mj2 mj2Var = this.a;
        cu6 cu6Var = mj2Var.N;
        ArrayList arrayList = mj2Var.I;
        if (cu6Var.f(j) == null) {
            gj2 I0 = mj2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantBanned.peer = tL_peerUser;
                tL_peerUser.user_id = j;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_channelParticipantBanned.peer = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_channelParticipantBanned.date = mj2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = ztc.h(mj2Var.getAccountInstance().a).n;
            mj2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            mj2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new si2(mj2Var, mj2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            mj2Var.L0(I0);
        }
    }

    @Override // fj2
    public final void a(TLRPC.User user) {
    }

    @Override // fj2
    public final void b(long j) {
    }
}
