// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q69 implements yh2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ bi2 b;
    public final /* synthetic */ ProfileActivity c;

    public q69(ProfileActivity profileActivity, TLRPC.Chat chat, bi2 bi2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = bi2Var;
    }

    @Override // yh2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, user, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // yh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (chat = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        bi2 bi2Var = this.b;
        if (!bi2Var.U || bi2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : bi2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof yi1) {
                yi1 yi1Var = (yi1) eVar;
                yi1Var.h1();
                cn.g3(new m98(yi1Var, b2, chat, (byte) 25));
                return;
            }
        }
    }
}
