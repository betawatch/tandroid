// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class j89 implements ai2 {
    public final /* synthetic */ gq3 a;
    public final /* synthetic */ k89 b;

    public j89(k89 k89Var, gq3 gq3Var) {
        this.b = k89Var;
        this.a = gq3Var;
    }

    @Override // ai2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        j38 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = j38.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // ai2
    public final void a(TLRPC.User user) {
    }
}
