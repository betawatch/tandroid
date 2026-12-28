// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fh2 implements if2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ uh2 d;

    public fh2(uh2 uh2Var, TLObject tLObject, long j, boolean z) {
        this.d = uh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // if2
    public final void a(qzc qzcVar) {
        this.d.E0(qzcVar);
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        uh2 uh2Var = this.d;
        nh2 nh2Var = uh2Var.p1;
        if (nh2Var != null) {
            long j = this.b;
            if (i == 1) {
                nh2Var.b(j);
            } else {
                nh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            uh2Var.removeSelfFromStack();
        }
    }
}
