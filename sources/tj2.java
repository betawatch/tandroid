// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tj2 implements rh2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ hk2 b;

    public tj2(hk2 hk2Var, TLObject tLObject) {
        this.b = hk2Var;
        this.a = tLObject;
    }

    @Override // rh2
    public final void a(TLRPC.User user) {
        this.b.E0(user);
    }

    @Override // rh2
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
