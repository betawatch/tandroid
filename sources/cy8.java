// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cy8 implements lf2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ of2 b;
    public final /* synthetic */ ProfileActivity c;

    public cy8(ProfileActivity profileActivity, TLRPC.Chat chat, of2 of2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = of2Var;
    }

    @Override // lf2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // lf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        of2 of2Var = this.b;
        if (!of2Var.R || of2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : of2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof fh1) {
                fh1 fh1Var = (fh1) eVar;
                fh1Var.a1();
                am.f3(new p98(fh1Var, X1, chat, (byte) 16));
                return;
            }
        }
    }
}
