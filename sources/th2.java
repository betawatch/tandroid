// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class th2 implements uf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ji2 d;

    public th2(ji2 ji2Var, TLObject tLObject, long j, boolean z) {
        this.d = ji2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
        this.d.x0(user);
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        ji2 ji2Var = this.d;
        ci2 ci2Var = ji2Var.m1;
        if (ci2Var != null) {
            long j = this.b;
            if (i == 1) {
                ci2Var.b(j);
            } else {
                ci2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            ji2Var.removeSelfFromStack();
        }
    }
}
