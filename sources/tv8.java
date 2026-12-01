// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tv8 implements qe2 {
    public final /* synthetic */ yk3 a;
    public final /* synthetic */ uv8 b;

    public tv8(uv8 uv8Var, yk3 yk3Var) {
        this.b = uv8Var;
        this.a = yk3Var;
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        nr7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = nr7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
    }
}
