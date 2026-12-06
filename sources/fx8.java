// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fx8 implements if2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ lf2 b;
    public final /* synthetic */ ProfileActivity c;

    public fx8(ProfileActivity profileActivity, TLRPC.Chat chat, lf2 lf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = lf2Var;
    }

    @Override // if2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        lf2 lf2Var = this.b;
        if (!lf2Var.R || lf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : lf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof dh1) {
                dh1 dh1Var = (dh1) eVar;
                dh1Var.Z0();
                ul.e3(new ic8(dh1Var, X1, chat, (byte) 15));
                return;
            }
        }
    }
}
