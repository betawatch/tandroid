// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kw8 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ lw8 b;

    public kw8(lw8 lw8Var, rl3 rl3Var) {
        this.b = lw8Var;
        this.a = rl3Var;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        ds7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ds7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
