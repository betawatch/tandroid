// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h09 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ i09 b;

    public h09(i09 i09Var, om3 om3Var) {
        this.b = i09Var;
        this.a = om3Var;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        uv7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = uv7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
