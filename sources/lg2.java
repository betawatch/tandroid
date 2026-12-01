// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lg2 implements qe2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ eh2 b;

    public lg2(eh2 eh2Var, TLObject tLObject) {
        this.b = eh2Var;
        this.a = tLObject;
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
        this.b.v0(user);
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.D0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
