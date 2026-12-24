// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bk2 implements ai2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ qk2 b;

    public bk2(qk2 qk2Var, TLObject tLObject) {
        this.b = qk2Var;
        this.a = tLObject;
    }

    @Override // ai2
    public final void a(TLRPC.User user) {
        this.b.E0(user);
    }

    @Override // ai2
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
