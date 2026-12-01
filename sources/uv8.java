// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uv8 implements qe2 {
    public final /* synthetic */ yk3 a;
    public final /* synthetic */ vv8 b;

    public uv8(vv8 vv8Var, yk3 yk3Var) {
        this.b = vv8Var;
        this.a = yk3Var;
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        or7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = or7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
    }
}
