// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gh2 implements jf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ vh2 d;

    public gh2(vh2 vh2Var, TLObject tLObject, long j, boolean z) {
        this.d = vh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // jf2
    public final void a(k2d k2dVar) {
        this.d.E0(k2dVar);
    }

    @Override // jf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        vh2 vh2Var = this.d;
        oh2 oh2Var = vh2Var.p1;
        if (oh2Var != null) {
            long j = this.b;
            if (i == 1) {
                oh2Var.b(j);
            } else {
                oh2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            vh2Var.removeSelfFromStack();
        }
    }
}
