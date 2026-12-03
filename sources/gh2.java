// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gh2 implements kh2 {
    public final /* synthetic */ rh2 a;

    public gh2(rh2 rh2Var) {
        this.a = rh2Var;
    }

    @Override // kh2
    public final void c(long j, TLObject tLObject) {
        rh2 rh2Var = this.a;
        am6 am6Var = rh2Var.K;
        ArrayList arrayList = rh2Var.F;
        if (am6Var.f(j) == null) {
            lh2 A0 = rh2Var.A0();
            arrayList.add(tLObject);
            rh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new xg2(rh2Var, rh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            rh2Var.D0(A0);
        }
    }

    @Override // kh2
    public final void d(long j) {
        rh2 rh2Var = this.a;
        am6 am6Var = rh2Var.K;
        ArrayList arrayList = rh2Var.F;
        if (am6Var.f(j) == null) {
            lh2 A0 = rh2Var.A0();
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
            tL_channelParticipantBanned.date = rh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = ygc.h(rh2Var.getAccountInstance().a).n;
            rh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            rh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new xg2(rh2Var, rh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            rh2Var.D0(A0);
        }
    }

    @Override // kh2
    public final void a(TLRPC.User user) {
    }

    @Override // kh2
    public final void b(long j) {
    }
}
