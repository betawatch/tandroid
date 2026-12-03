// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k57 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ zl6 e;
    public final /* synthetic */ yg7 f;
    public final /* synthetic */ o57 h;

    public k57(o57 o57Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, zl6 zl6Var, yg7 yg7Var) {
        this.h = o57Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = zl6Var;
        this.f = yg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o57 o57Var = this.h;
        if (o57Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = yg7.i1(this.a);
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
        int i2 = o57Var.j0 + 1;
        o57Var.j0 = i2;
        o57Var.k0 = ConnectionsManager.getInstance(o57Var.f).sendRequest(tL_channels_getParticipants, new cv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
