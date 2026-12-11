// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gh2 implements lf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ zh2 b;

    public gh2(zh2 zh2Var, TLObject tLObject) {
        this.b = zh2Var;
        this.a = tLObject;
    }

    @Override // lf2
    public final void a(TLRPC.User user) {
        this.b.x0(user);
    }

    @Override // lf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.F0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
