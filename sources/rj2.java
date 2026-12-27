// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rj2 implements rh2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hk2 d;

    public rj2(hk2 hk2Var, TLObject tLObject, long j, boolean z) {
        this.d = hk2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // rh2
    public final void a(TLRPC.User user) {
        this.d.E0(user);
    }

    @Override // rh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        hk2 hk2Var = this.d;
        ak2 ak2Var = hk2Var.p1;
        if (ak2Var != null) {
            long j = this.b;
            if (i == 1) {
                ak2Var.b(j);
            } else {
                ak2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            hk2Var.removeSelfFromStack();
        }
    }
}
