// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf2 b;

    public /* synthetic */ ef2(lf2 lf2Var, byte b) {
        this.a = b;
        this.b = lf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lf2 lf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = lf2Var.w;
                if2 if2Var = lf2Var.Y0;
                if (if2Var != null) {
                    if2Var.b(0, lf2Var.L ? lf2Var.N : null, null, lf2Var.T);
                }
                Bundle k = gu2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", lf2Var.x.id);
                if (!lf2Var.getMessagesController().C(k, lf2Var, null, null)) {
                    lf2Var.q0(false);
                    break;
                } else {
                    gw1 gw1Var = new gw1(k);
                    lf2Var.presentFragment(gw1Var, true);
                    if (h41.a(gw1Var)) {
                        if (!lf2Var.a1) {
                            if (!lf2Var.M && lf2Var.L) {
                                h41.C(user.first_name, gw1Var).j();
                                break;
                            }
                        } else if (lf2Var.L) {
                            String str = user.first_name;
                            g31 g31Var = new g31(gw1Var.getParentActivity(), gw1Var.Da);
                            g31Var.h(R.raw.ic_admin, "Shield");
                            to9.r("UserAddedAsAdminHint", null, 2131743365, new Object[]{str}, g31Var.b);
                            z31.g(gw1Var, g31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                lf2Var.o0(false);
                break;
            default:
                if (lf2Var.r) {
                    long j = lf2Var.n;
                    wd[] wdVarArr = {new wd(3, null, lf2Var.getParentActivity())};
                    lf2Var.getMessagesController().r5(lf2Var.s, j, true, false, true, new aj0(wdVarArr, (byte) 4), new aj0(wdVarArr, (byte) 5));
                    wdVarArr[0].t(300L);
                }
                if2 if2Var2 = lf2Var.Y0;
                if (if2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!lf2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!lf2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    if2Var2.b(i, tL_chatAdminRights, lf2Var.P, lf2Var.T);
                    lf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
