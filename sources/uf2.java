// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uf2 implements zd2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ ig2 b;

    public uf2(ig2 ig2Var, TLObject tLObject) {
        this.b = ig2Var;
        this.a = tLObject;
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
        this.b.D0(s8dVar);
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = jqbVar;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.M0(channelParticipant, jqbVar, tL_chatBannedRights);
        }
    }
}
