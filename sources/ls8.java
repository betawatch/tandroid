// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ls8 implements vd2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ yd2 b;
    public final /* synthetic */ ProfileActivity c;

    public ls8(ProfileActivity profileActivity, TLRPC.Chat chat, yd2 yd2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = yd2Var;
    }

    @Override // vd2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // vd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        yd2 yd2Var = this.b;
        if (!yd2Var.R || yd2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : yd2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof yf1) {
                yf1 yf1Var = (yf1) eVar;
                yf1Var.Y0();
                gl.d3(new a88(yf1Var, X1, chat, (byte) 14));
                return;
            }
        }
    }
}
