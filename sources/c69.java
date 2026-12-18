// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c69 implements xg2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ ah2 b;
    public final /* synthetic */ ProfileActivity c;

    public c69(ProfileActivity profileActivity, TLRPC.Chat chat, ah2 ah2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = ah2Var;
    }

    @Override // xg2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, user, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // xg2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
        if (X1 == null || (chat = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        ah2 ah2Var = this.b;
        if (!ah2Var.U || ah2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : ah2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof ci1) {
                ci1 ci1Var = (ci1) eVar;
                ci1Var.h1();
                cm.f3(new yf8(ci1Var, X1, chat, (byte) 21));
                return;
            }
        }
    }
}
