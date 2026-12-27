// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class i79 implements qh2 {
    public final /* synthetic */ yp3 a;
    public final /* synthetic */ j79 b;

    public i79(j79 j79Var, yp3 yp3Var) {
        this.b = j79Var;
        this.a = yp3Var;
    }

    @Override // qh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        q28 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = q28.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // qh2
    public final void a(TLRPC.User user) {
    }
}
