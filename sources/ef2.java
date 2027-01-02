// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef2 implements gf2 {
    public final /* synthetic */ nf2 a;

    public ef2(nf2 nf2Var) {
        this.a = nf2Var;
    }

    @Override // gf2
    public final void a(long j) {
        nf2 nf2Var = this.a;
        rd7 messagesController = nf2Var.getMessagesController();
        ArrayList arrayList = nf2Var.I;
        xj6 xj6Var = nf2Var.N;
        w8d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            pm.i3(new x92(this, b2, (byte) 16), 200L);
        }
        if (xj6Var.f(j) == null) {
            hf2 I0 = nf2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            umc umcVar = new umc();
            tL_channelParticipantAdmin.peer = umcVar;
            umcVar.user_id = b2.id;
            tL_channelParticipantAdmin.date = nf2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = yhf.h(nf2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            xj6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            nf2Var.L0(I0);
        }
    }

    @Override // gf2
    public final void b(long j, TLObject tLObject) {
        if (tLObject != null) {
            nf2 nf2Var = this.a;
            xj6 xj6Var = nf2Var.N;
            ArrayList arrayList = nf2Var.I;
            if (xj6Var.f(j) == null) {
                hf2 I0 = nf2Var.I0();
                arrayList.add(tLObject);
                nf2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                nf2Var.L0(I0);
            }
        }
    }

    @Override // gf2
    public final void n(w8d w8dVar) {
        this.a.E0(w8dVar);
    }

    @Override // gf2
    public final void c(long j) {
    }
}
