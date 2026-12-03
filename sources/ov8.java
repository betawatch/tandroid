// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ov8 implements df2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ gf2 b;
    public final /* synthetic */ ProfileActivity c;

    public ov8(ProfileActivity profileActivity, TLRPC.Chat chat, gf2 gf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = gf2Var;
    }

    @Override // df2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        gf2 gf2Var = this.b;
        if (!gf2Var.R || gf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : gf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof xg1) {
                xg1 xg1Var = (xg1) eVar;
                xg1Var.Z0();
                ol.d3(new ab8(xg1Var, X1, chat, (byte) 14));
                return;
            }
        }
    }
}
