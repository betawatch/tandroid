// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qe7 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ fv6 e;
    public final /* synthetic */ kq7 f;
    public final /* synthetic */ ue7 h;

    public qe7(ue7 ue7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, fv6 fv6Var, kq7 kq7Var) {
        this.h = ue7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = fv6Var;
        this.f = kq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ue7 ue7Var = this.h;
        if (ue7Var.I != this) {
            return;
        }
        wyc wycVar = new wyc();
        wycVar.channel = kq7.k1(this.a);
        wycVar.limit = 20;
        wycVar.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        wycVar.filter = tL_channelParticipantsMentions;
        int i2 = ue7Var.m0 + 1;
        ue7Var.m0 = i2;
        ue7Var.n0 = ConnectionsManager.getInstance(ue7Var.f).sendRequest(wycVar, new vw0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
