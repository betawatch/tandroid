// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f09 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ g09 b;

    public f09(g09 g09Var, om3 om3Var) {
        this.b = g09Var;
        this.a = om3Var;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        sv7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = sv7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
