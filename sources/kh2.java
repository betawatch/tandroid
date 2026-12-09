// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kh2 implements mf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ai2 d;

    public kh2(ai2 ai2Var, TLObject tLObject, long j, boolean z) {
        this.d = ai2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // mf2
    public final void a(TLRPC.User user) {
        this.d.w0(user);
    }

    @Override // mf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        ai2 ai2Var = this.d;
        th2 th2Var = ai2Var.m1;
        if (th2Var != null) {
            long j = this.b;
            if (i == 1) {
                th2Var.b(j);
            } else {
                th2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            ai2Var.removeSelfFromStack();
        }
    }
}
