// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we2 b;

    public /* synthetic */ pe2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        we2 we2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = we2Var.w;
                te2 te2Var = we2Var.Y0;
                if (te2Var != null) {
                    te2Var.b(0, we2Var.L ? we2Var.N : null, null, we2Var.T);
                }
                Bundle l = ht2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", we2Var.x.id);
                if (!we2Var.getMessagesController().C(l, we2Var, null, null)) {
                    we2Var.q0(false);
                    break;
                } else {
                    zv1 zv1Var = new zv1(l);
                    we2Var.presentFragment(zv1Var, true);
                    if (d41.a(zv1Var)) {
                        if (!we2Var.a1) {
                            if (!we2Var.M && we2Var.L) {
                                d41.C(user.first_name, zv1Var).j();
                                break;
                            }
                        } else if (we2Var.L) {
                            String str = user.first_name;
                            c31 c31Var = new c31(zv1Var.getParentActivity(), zv1Var.Ca);
                            c31Var.h(R.raw.ic_admin, "Shield");
                            mk9.r("UserAddedAsAdminHint", null, 2131743391, new Object[]{str}, c31Var.b);
                            v31.g(zv1Var, c31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                we2Var.o0(false);
                break;
            default:
                if (we2Var.r) {
                    long j = we2Var.n;
                    ie[] ieVarArr = {new ie(3, null, we2Var.getParentActivity())};
                    we2Var.getMessagesController().r5(we2Var.s, j, true, false, true, new xi0(ieVarArr, (byte) 4), new xi0(ieVarArr, (byte) 5));
                    ieVarArr[0].q(300L);
                }
                te2 te2Var2 = we2Var.Y0;
                if (te2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = we2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!we2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!we2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    te2Var2.b(i, tL_chatAdminRights, we2Var.P, we2Var.T);
                    we2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
