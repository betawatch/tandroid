// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tf2 implements zd2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ig2 d;

    public tf2(ig2 ig2Var, TLObject tLObject, long j, boolean z) {
        this.d = ig2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
        this.d.D0(s8dVar);
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = jqbVar;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        ig2 ig2Var = this.d;
        bg2 bg2Var = ig2Var.p1;
        if (bg2Var != null) {
            long j = this.b;
            if (i == 1) {
                bg2Var.b(j);
            } else {
                bg2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            ig2Var.removeSelfFromStack();
        }
    }
}
