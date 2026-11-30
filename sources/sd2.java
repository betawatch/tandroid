// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd2 b;

    public /* synthetic */ sd2(zd2 zd2Var, byte b) {
        this.a = b;
        this.b = zd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zd2 zd2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = zd2Var.w;
                wd2 wd2Var = zd2Var.Y0;
                if (wd2Var != null) {
                    wd2Var.b(0, zd2Var.L ? zd2Var.N : null, null, zd2Var.T);
                }
                Bundle l = ls2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", zd2Var.x.id);
                if (!zd2Var.getMessagesController().C(l, zd2Var, null, null)) {
                    zd2Var.p0(false);
                    break;
                } else {
                    cv1 cv1Var = new cv1(l);
                    zd2Var.presentFragment(cv1Var, true);
                    if (e31.a(cv1Var)) {
                        if (!zd2Var.a1) {
                            if (!zd2Var.M && zd2Var.L) {
                                e31.C(user.first_name, cv1Var).j();
                                break;
                            }
                        } else if (zd2Var.L) {
                            String str = user.first_name;
                            d21 d21Var = new d21(cv1Var.getParentActivity(), cv1Var.Da);
                            d21Var.h(R.raw.ic_admin, "Shield");
                            jl9.q("UserAddedAsAdminHint", null, 2131743415, new Object[]{str}, d21Var.b);
                            w21.g(cv1Var, d21Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                zd2Var.n0(false);
                break;
            default:
                if (zd2Var.r) {
                    long j = zd2Var.n;
                    id[] idVarArr = {new id(3, null, zd2Var.getParentActivity())};
                    zd2Var.getMessagesController().q5(zd2Var.s, j, true, false, true, new xh0(idVarArr, (byte) 4), new xh0(idVarArr, (byte) 5));
                    idVarArr[0].q(300L);
                }
                wd2 wd2Var2 = zd2Var.Y0;
                if (wd2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = zd2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!zd2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!zd2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    wd2Var2.b(i, tL_chatAdminRights, zd2Var.P, zd2Var.T);
                    zd2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
