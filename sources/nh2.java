// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;

    public /* synthetic */ nh2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh2 uh2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = uh2Var.w;
                rh2 rh2Var = uh2Var.b1;
                if (rh2Var != null) {
                    rh2Var.b(0, uh2Var.O ? uh2Var.Q : null, null, uh2Var.W);
                }
                Bundle m = sw2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", uh2Var.x.id);
                if (!uh2Var.getMessagesController().C(m, uh2Var, null, null)) {
                    uh2Var.y0(false);
                    break;
                } else {
                    rx1 rx1Var = new rx1(m);
                    uh2Var.presentFragment(rx1Var, true);
                    if (x51.a(rx1Var)) {
                        if (!uh2Var.d1) {
                            if (!uh2Var.P && uh2Var.O) {
                                x51.C(user.first_name, rx1Var).j();
                                break;
                            }
                        } else if (uh2Var.O) {
                            String str = user.first_name;
                            x41 x41Var = new x41(rx1Var.getParentActivity(), rx1Var.Na);
                            x41Var.h(R.raw.ic_admin, "Shield");
                            de9.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, x41Var.b);
                            q51.g(rx1Var, x41Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                uh2Var.w0(false);
                break;
            default:
                if (uh2Var.r) {
                    long j = uh2Var.n;
                    df[] dfVarArr = {new df(3, null, uh2Var.getParentActivity())};
                    uh2Var.getMessagesController().x5(uh2Var.s, j, true, false, true, new pk0(dfVarArr, (byte) 4), new pk0(dfVarArr, (byte) 5));
                    dfVarArr[0].r(300L);
                }
                rh2 rh2Var2 = uh2Var.b1;
                if (rh2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = uh2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!uh2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!uh2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    rh2Var2.b(i, tL_chatAdminRights, uh2Var.S, uh2Var.W);
                    uh2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
