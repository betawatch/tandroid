// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj2 implements qh2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gk2 d;

    public qj2(gk2 gk2Var, TLObject tLObject, long j, boolean z) {
        this.d = gk2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // qh2
    public final void a(TLRPC.User user) {
        this.d.E0(user);
    }

    @Override // qh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        gk2 gk2Var = this.d;
        zj2 zj2Var = gk2Var.p1;
        if (zj2Var != null) {
            long j = this.b;
            if (i == 1) {
                zj2Var.b(j);
            } else {
                zj2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            gk2Var.removeSelfFromStack();
        }
    }
}
