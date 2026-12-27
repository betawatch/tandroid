// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l79 implements rh2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ ProfileActivity c;

    public l79(ProfileActivity profileActivity, TLRPC.Chat chat, uh2 uh2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = uh2Var;
    }

    @Override // rh2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, user, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // rh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (chat = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        uh2 uh2Var = this.b;
        if (!uh2Var.U || uh2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : uh2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof ui1) {
                ui1 ui1Var = (ui1) eVar;
                ui1Var.h1();
                an.h3(new m98(ui1Var, b2, chat, (byte) 26));
                return;
            }
        }
    }
}
