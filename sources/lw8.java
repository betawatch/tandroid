// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lw8 implements ef2 {
    public final /* synthetic */ sl3 a;
    public final /* synthetic */ mw8 b;

    public lw8(mw8 mw8Var, sl3 sl3Var) {
        this.b = mw8Var;
        this.a = sl3Var;
    }

    @Override // ef2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        es7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = es7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // ef2
    public final void a(TLRPC.User user) {
    }
}
