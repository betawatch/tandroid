// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah2 b;

    public /* synthetic */ tg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah2 ah2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = ah2Var.w;
                xg2 xg2Var = ah2Var.b1;
                if (xg2Var != null) {
                    xg2Var.b(0, ah2Var.O ? ah2Var.Q : null, null, ah2Var.W);
                }
                Bundle m = xv2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", ah2Var.x.id);
                if (!ah2Var.getMessagesController().C(m, ah2Var, null, null)) {
                    ah2Var.x0(false);
                    break;
                } else {
                    zw1 zw1Var = new zw1(m);
                    ah2Var.presentFragment(zw1Var, true);
                    if (d51.a(zw1Var)) {
                        if (!ah2Var.d1) {
                            if (!ah2Var.P && ah2Var.O) {
                                d51.C(user.first_name, zw1Var).j();
                                break;
                            }
                        } else if (ah2Var.O) {
                            String str = user.first_name;
                            d41 d41Var = new d41(zw1Var.getParentActivity(), zw1Var.Ka);
                            d41Var.h(R.raw.ic_admin, "Shield");
                            le9.r("UserAddedAsAdminHint", null, 2131743290, new Object[]{str}, d41Var.b);
                            w41.g(zw1Var, d41Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                ah2Var.v0(false);
                break;
            default:
                if (ah2Var.r) {
                    long j = ah2Var.n;
                    ee[] eeVarArr = {new ee(3, null, ah2Var.getParentActivity())};
                    ah2Var.getMessagesController().r5(ah2Var.s, j, true, false, true, new sj0(eeVarArr, (byte) 4), new sj0(eeVarArr, (byte) 5));
                    eeVarArr[0].r(300L);
                }
                xg2 xg2Var2 = ah2Var.b1;
                if (xg2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = ah2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!ah2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!ah2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    xg2Var2.b(i, tL_chatAdminRights, ah2Var.S, ah2Var.W);
                    ah2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
