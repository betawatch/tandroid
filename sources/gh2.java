// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gh2 implements if2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wh2 d;

    public gh2(wh2 wh2Var, TLObject tLObject, long j, boolean z) {
        this.d = wh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // if2
    public final void a(TLRPC.User user) {
        this.d.w0(user);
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
        wh2 wh2Var = this.d;
        ph2 ph2Var = wh2Var.m1;
        if (ph2Var != null) {
            long j = this.b;
            if (i == 1) {
                ph2Var.b(j);
            } else {
                ph2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            wh2Var.removeSelfFromStack();
        }
    }
}
