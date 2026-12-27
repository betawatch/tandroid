// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ce7 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ dv6 e;
    public final /* synthetic */ wp7 f;
    public final /* synthetic */ ge7 h;

    public ce7(ge7 ge7Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, dv6 dv6Var, wp7 wp7Var) {
        this.h = ge7Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = dv6Var;
        this.f = wp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ge7 ge7Var = this.h;
        if (ge7Var.I != this) {
            return;
        }
        oxc oxcVar = new oxc();
        oxcVar.channel = wp7.k1(this.a);
        oxcVar.limit = 20;
        oxcVar.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        oxcVar.filter = tL_channelParticipantsMentions;
        int i2 = ge7Var.m0 + 1;
        ge7Var.m0 = i2;
        ge7Var.n0 = ConnectionsManager.getInstance(ge7Var.f).sendRequest(oxcVar, new vw0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
