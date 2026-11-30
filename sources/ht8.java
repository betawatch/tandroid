// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ht8 implements vd2 {
    public final /* synthetic */ dk3 a;
    public final /* synthetic */ it8 b;

    public ht8(it8 it8Var, dk3 dk3Var) {
        this.b = it8Var;
        this.a = dk3Var;
    }

    @Override // vd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        ep7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ep7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // vd2
    public final void a(TLRPC.User user) {
    }
}
