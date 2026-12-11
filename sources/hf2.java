// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of2 b;

    public /* synthetic */ hf2(of2 of2Var, byte b) {
        this.a = b;
        this.b = of2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        of2 of2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = of2Var.w;
                lf2 lf2Var = of2Var.Y0;
                if (lf2Var != null) {
                    lf2Var.b(0, of2Var.L ? of2Var.N : null, null, of2Var.T);
                }
                Bundle k = ku2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", of2Var.x.id);
                if (!of2Var.getMessagesController().C(k, of2Var, null, null)) {
                    of2Var.r0(false);
                    break;
                } else {
                    hw1 hw1Var = new hw1(k);
                    of2Var.presentFragment(hw1Var, true);
                    if (m41.a(hw1Var)) {
                        if (!of2Var.a1) {
                            if (!of2Var.M && of2Var.L) {
                                m41.C(user.first_name, hw1Var).j();
                                break;
                            }
                        } else if (of2Var.L) {
                            String str = user.first_name;
                            l31 l31Var = new l31(hw1Var.getParentActivity(), hw1Var.Ha);
                            l31Var.h(R.raw.ic_admin, "Shield");
                            gp9.r("UserAddedAsAdminHint", null, 2131743342, new Object[]{str}, l31Var.b);
                            e41.g(hw1Var, l31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                of2Var.p0(false);
                break;
            default:
                if (of2Var.r) {
                    long j = of2Var.n;
                    ce[] ceVarArr = {new ce(3, null, of2Var.getParentActivity())};
                    of2Var.getMessagesController().r5(of2Var.s, j, true, false, true, new gj0(ceVarArr, (byte) 4), new gj0(ceVarArr, (byte) 5));
                    ceVarArr[0].r(300L);
                }
                lf2 lf2Var2 = of2Var.Y0;
                if (lf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = of2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!of2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!of2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    lf2Var2.b(i, tL_chatAdminRights, of2Var.P, of2Var.T);
                    of2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
