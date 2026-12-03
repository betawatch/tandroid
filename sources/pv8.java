// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pv8 implements ef2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ hf2 b;
    public final /* synthetic */ ProfileActivity c;

    public pv8(ProfileActivity profileActivity, TLRPC.Chat chat, hf2 hf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = hf2Var;
    }

    @Override // ef2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // ef2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        hf2 hf2Var = this.b;
        if (!hf2Var.R || hf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : hf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof yg1) {
                yg1 yg1Var = (yg1) eVar;
                yg1Var.Z0();
                pl.e3(new bb8(yg1Var, X1, chat, (byte) 14));
                return;
            }
        }
    }
}
