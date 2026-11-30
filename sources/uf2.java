// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uf2 implements vd2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kg2 d;

    public uf2(kg2 kg2Var, TLObject tLObject, long j, boolean z) {
        this.d = kg2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // vd2
    public final void a(TLRPC.User user) {
        this.d.u0(user);
    }

    @Override // vd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        kg2 kg2Var = this.d;
        dg2 dg2Var = kg2Var.m1;
        if (dg2Var != null) {
            long j = this.b;
            if (i == 1) {
                dg2Var.b(j);
            } else {
                dg2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            kg2Var.removeSelfFromStack();
        }
    }
}
