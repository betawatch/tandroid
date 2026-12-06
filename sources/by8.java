// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class by8 implements if2 {
    public final /* synthetic */ xl3 a;
    public final /* synthetic */ cy8 b;

    public by8(cy8 cy8Var, xl3 xl3Var) {
        this.b = cy8Var;
        this.a = xl3Var;
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        yt7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = yt7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // if2
    public final void a(TLRPC.User user) {
    }
}
