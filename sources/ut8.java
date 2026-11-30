// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ut8 implements wd2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ zd2 b;
    public final /* synthetic */ ProfileActivity c;

    public ut8(ProfileActivity profileActivity, TLRPC.Chat chat, zd2 zd2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = zd2Var;
    }

    @Override // wd2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // wd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        zd2 zd2Var = this.b;
        if (!zd2Var.R || zd2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : zd2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof yf1) {
                yf1 yf1Var = (yf1) eVar;
                yf1Var.Y0();
                hl.d3(new h98(yf1Var, X1, chat, (byte) 14));
                return;
            }
        }
    }
}
