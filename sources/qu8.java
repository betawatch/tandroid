// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qu8 implements wd2 {
    public final /* synthetic */ gk3 a;
    public final /* synthetic */ ru8 b;

    public qu8(ru8 ru8Var, gk3 gk3Var) {
        this.b = ru8Var;
        this.a = gk3Var;
    }

    @Override // wd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        lq7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = lq7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // wd2
    public final void a(TLRPC.User user) {
    }
}
