// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class h89 implements rh2 {
    public final /* synthetic */ zp3 a;
    public final /* synthetic */ i89 b;

    public h89(i89 i89Var, zp3 zp3Var) {
        this.b = i89Var;
        this.a = zp3Var;
    }

    @Override // rh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        e38 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = e38.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // rh2
    public final void a(TLRPC.User user) {
    }
}
