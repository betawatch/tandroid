// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ly8 implements mf2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ pf2 b;
    public final /* synthetic */ ProfileActivity c;

    public ly8(ProfileActivity profileActivity, TLRPC.Chat chat, pf2 pf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = pf2Var;
    }

    @Override // mf2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // mf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        pf2 pf2Var = this.b;
        if (!pf2Var.R || pf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : pf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof hh1) {
                hh1 hh1Var = (hh1) eVar;
                hh1Var.Z0();
                bm.f3(new wd8(hh1Var, X1, chat, (byte) 14));
                return;
            }
        }
    }
}
