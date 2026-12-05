// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rx8 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ sx8 b;

    public rx8(sx8 sx8Var, rl3 rl3Var) {
        this.b = sx8Var;
        this.a = rl3Var;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        rt7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = rt7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
