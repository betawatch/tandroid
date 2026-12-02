// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lw8 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ mw8 b;

    public lw8(mw8 mw8Var, rl3 rl3Var) {
        this.b = mw8Var;
        this.a = rl3Var;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        es7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = es7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
