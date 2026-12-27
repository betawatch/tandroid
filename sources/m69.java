// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m69 implements qh2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ ProfileActivity c;

    public m69(ProfileActivity profileActivity, TLRPC.Chat chat, th2 th2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = th2Var;
    }

    @Override // qh2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, user, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // qh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (chat = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        th2 th2Var = this.b;
        if (!th2Var.U || th2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : th2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof ti1) {
                ti1 ti1Var = (ti1) eVar;
                ti1Var.h1();
                an.h3(new h98(ti1Var, b2, chat, (byte) 25));
                return;
            }
        }
    }
}
