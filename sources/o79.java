// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o79 implements ai2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ di2 b;
    public final /* synthetic */ ProfileActivity c;

    public o79(ProfileActivity profileActivity, TLRPC.Chat chat, di2 di2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = di2Var;
    }

    @Override // ai2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, user, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // ai2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
        if (a2 == null || (chat = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        di2 di2Var = this.b;
        if (!di2Var.U || di2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : di2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof aj1) {
                aj1 aj1Var = (aj1) eVar;
                aj1Var.h1();
                cn.g3(new r98(aj1Var, a2, chat, (byte) 26));
                return;
            }
        }
    }
}
