// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class m79 implements yh2 {
    public final /* synthetic */ eq3 a;
    public final /* synthetic */ n79 b;

    public m79(n79 n79Var, eq3 eq3Var) {
        this.b = n79Var;
        this.a = eq3Var;
    }

    @Override // yh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        v28 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = v28.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // yh2
    public final void a(TLRPC.User user) {
    }
}
