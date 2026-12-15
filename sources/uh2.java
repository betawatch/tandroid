// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uh2 implements uf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ ji2 b;

    public uh2(ji2 ji2Var, TLObject tLObject) {
        this.b = ji2Var;
        this.a = tLObject;
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
        this.b.x0(user);
    }

    @Override // uf2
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
