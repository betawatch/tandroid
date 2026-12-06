// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c67 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ qm6 e;
    public final /* synthetic */ qh7 f;
    public final /* synthetic */ g67 h;

    public c67(g67 g67Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, qm6 qm6Var, qh7 qh7Var) {
        this.h = g67Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = qm6Var;
        this.f = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g67 g67Var = this.h;
        if (g67Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = qh7.i1(this.a);
        tL_channels_getParticipants.limit = 20;
        tL_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = g67Var.j0 + 1;
        g67Var.j0 = i2;
        g67Var.k0 = ConnectionsManager.getInstance(g67Var.f).sendRequest(tL_channels_getParticipants, new iv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
