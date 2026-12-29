// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o09 implements jf2 {
    public final /* synthetic */ bxb a;
    public final /* synthetic */ mf2 b;
    public final /* synthetic */ ProfileActivity c;

    public o09(ProfileActivity profileActivity, bxb bxbVar, mf2 mf2Var) {
        this.c = profileActivity;
        this.a = bxbVar;
        this.b = mf2Var;
    }

    @Override // jf2
    public final void a(k2d k2dVar) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, k2dVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // jf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        bxb bxbVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (bxbVar = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        mf2 mf2Var = this.b;
        if (!mf2Var.U || mf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : mf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof kh1) {
                kh1 kh1Var = (kh1) eVar;
                kh1Var.h1();
                nm.h3(new s28(kh1Var, b2, bxbVar, (byte) 28));
                return;
            }
        }
    }
}
