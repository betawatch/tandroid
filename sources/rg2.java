// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rg2 implements te2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hh2 d;

    public rg2(hh2 hh2Var, TLObject tLObject, long j, boolean z) {
        this.d = hh2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // te2
    public final void a(TLRPC.User user) {
        this.d.w0(user);
    }

    @Override // te2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        hh2 hh2Var = this.d;
        ah2 ah2Var = hh2Var.m1;
        if (ah2Var != null) {
            long j = this.b;
            if (i == 1) {
                ah2Var.b(j);
            } else {
                ah2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            hh2Var.removeSelfFromStack();
        }
    }
}
