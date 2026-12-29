// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lh2 implements oh2 {
    public final /* synthetic */ vh2 a;

    public lh2(vh2 vh2Var) {
        this.a = vh2Var;
    }

    @Override // oh2
    public final void c(long j, TLObject tLObject) {
        vh2 vh2Var = this.a;
        sp6 sp6Var = vh2Var.N;
        ArrayList arrayList = vh2Var.I;
        if (sp6Var.f(j) == null) {
            ph2 I0 = vh2Var.I0();
            arrayList.add(tLObject);
            vh2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new bh2(vh2Var, vh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            vh2Var.L0(I0);
        }
    }

    @Override // oh2
    public final void d(long j) {
        vh2 vh2Var = this.a;
        sp6 sp6Var = vh2Var.N;
        ArrayList arrayList = vh2Var.I;
        if (sp6Var.f(j) == null) {
            ph2 I0 = vh2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                llc llcVar = new llc();
                tL_channelParticipantBanned.peer = llcVar;
                llcVar.user_id = j;
            } else {
                hlc hlcVar = new hlc();
                tL_channelParticipantBanned.peer = hlcVar;
                hlcVar.channel_id = -j;
            }
            tL_channelParticipantBanned.date = vh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = t9f.h(vh2Var.getAccountInstance().a).n;
            vh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            vh2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new bh2(vh2Var, vh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            vh2Var.L0(I0);
        }
    }

    @Override // oh2
    public final void a(k2d k2dVar) {
    }

    @Override // oh2
    public final void b(long j) {
    }
}
