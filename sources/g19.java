// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g19 implements jf2 {
    public final /* synthetic */ an3 a;
    public final /* synthetic */ h19 b;

    public g19(h19 h19Var, an3 an3Var) {
        this.b = h19Var;
        this.a = an3Var;
    }

    @Override // jf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        ex7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ex7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // jf2
    public final void a(k2d k2dVar) {
    }
}
