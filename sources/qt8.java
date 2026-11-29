// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qt8 implements te2 {
    public final /* synthetic */ bl3 a;
    public final /* synthetic */ rt8 b;

    public qt8(rt8 rt8Var, bl3 bl3Var) {
        this.b = rt8Var;
        this.a = bl3Var;
    }

    @Override // te2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        op7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = op7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // te2
    public final void a(TLRPC.User user) {
    }
}
