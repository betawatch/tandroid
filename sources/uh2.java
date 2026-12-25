// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ uh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi2 bi2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = bi2Var.w;
                yh2 yh2Var = bi2Var.b1;
                if (yh2Var != null) {
                    yh2Var.b(0, bi2Var.O ? bi2Var.Q : null, null, bi2Var.W);
                }
                Bundle m = yw2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", bi2Var.x.id);
                if (!bi2Var.getMessagesController().C(m, bi2Var, null, null)) {
                    bi2Var.y0(false);
                    break;
                } else {
                    wx1 wx1Var = new wx1(m);
                    bi2Var.presentFragment(wx1Var, true);
                    if (b61.a(wx1Var)) {
                        if (!bi2Var.d1) {
                            if (!bi2Var.P && bi2Var.O) {
                                b61.C(user.first_name, wx1Var).j();
                                break;
                            }
                        } else if (bi2Var.O) {
                            String str = user.first_name;
                            b51 b51Var = new b51(wx1Var.getParentActivity(), wx1Var.Ma);
                            b51Var.h(R.raw.ic_admin, "Shield");
                            hd9.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, b51Var.b);
                            u51.g(wx1Var, b51Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                bi2Var.w0(false);
                break;
            default:
                if (bi2Var.r) {
                    long j = bi2Var.n;
                    ef[] efVarArr = {new ef(3, null, bi2Var.getParentActivity())};
                    bi2Var.getMessagesController().w5(bi2Var.s, j, true, false, true, new sk0(efVarArr, (byte) 4), new sk0(efVarArr, (byte) 5));
                    efVarArr[0].r(300L);
                }
                yh2 yh2Var2 = bi2Var.b1;
                if (yh2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = bi2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!bi2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!bi2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    yh2Var2.b(i, tL_chatAdminRights, bi2Var.S, bi2Var.W);
                    bi2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
