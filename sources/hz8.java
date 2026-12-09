// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hz8 implements mf2 {
    public final /* synthetic */ bm3 a;
    public final /* synthetic */ iz8 b;

    public hz8(iz8 iz8Var, bm3 bm3Var) {
        this.b = iz8Var;
        this.a = bm3Var;
    }

    @Override // mf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        dv7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = dv7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // mf2
    public final void a(TLRPC.User user) {
    }
}
