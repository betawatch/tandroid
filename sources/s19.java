// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class s19 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ t19 b;

    public s19(t19 t19Var, om3 om3Var) {
        this.b = t19Var;
        this.a = om3Var;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        xw7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = xw7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
