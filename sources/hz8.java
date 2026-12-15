// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hz8 implements uf2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ xf2 b;
    public final /* synthetic */ ProfileActivity c;

    public hz8(ProfileActivity profileActivity, TLRPC.Chat chat, xf2 xf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = xf2Var;
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        xf2 xf2Var = this.b;
        if (!xf2Var.R || xf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : xf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof ih1) {
                ih1 ih1Var = (ih1) eVar;
                ih1Var.a1();
                bm.f3(new va8(ih1Var, X1, chat, (byte) 18));
                return;
            }
        }
    }
}
