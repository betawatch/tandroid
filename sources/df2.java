// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class df2 implements gf2 {
    public final /* synthetic */ nf2 a;

    public df2(nf2 nf2Var) {
        this.a = nf2Var;
    }

    @Override // gf2
    public final void b(long j, TLObject tLObject) {
        nf2 nf2Var = this.a;
        xj6 xj6Var = nf2Var.N;
        ArrayList arrayList = nf2Var.I;
        if (xj6Var.f(j) == null) {
            hf2 I0 = nf2Var.I0();
            arrayList.add(tLObject);
            nf2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new te2(nf2Var, nf2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            nf2Var.L0(I0);
        }
    }

    @Override // gf2
    public final void c(long j) {
        nf2 nf2Var = this.a;
        xj6 xj6Var = nf2Var.N;
        ArrayList arrayList = nf2Var.I;
        if (xj6Var.f(j) == null) {
            hf2 I0 = nf2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                umc umcVar = new umc();
                tL_channelParticipantBanned.peer = umcVar;
                umcVar.user_id = j;
            } else {
                qmc qmcVar = new qmc();
                tL_channelParticipantBanned.peer = qmcVar;
                qmcVar.channel_id = -j;
            }
            tL_channelParticipantBanned.date = nf2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = yhf.h(nf2Var.getAccountInstance().a).n;
            nf2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            nf2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new te2(nf2Var, nf2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            nf2Var.L0(I0);
        }
    }

    @Override // gf2
    public final void a(long j) {
    }

    @Override // gf2
    public final void n(w8d w8dVar) {
    }
}
