// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sj2 implements qh2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ gk2 b;

    public sj2(gk2 gk2Var, TLObject tLObject) {
        this.b = gk2Var;
        this.a = tLObject;
    }

    @Override // qh2
    public final void a(TLRPC.User user) {
        this.b.E0(user);
    }

    @Override // qh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.M0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
