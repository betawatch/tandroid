// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ rd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = yd2Var.w;
                vd2 vd2Var = yd2Var.Y0;
                if (vd2Var != null) {
                    vd2Var.b(0, yd2Var.L ? yd2Var.N : null, null, yd2Var.T);
                }
                Bundle l = ks2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", yd2Var.x.id);
                if (!yd2Var.getMessagesController().C(l, yd2Var, null, null)) {
                    yd2Var.o0(false);
                    break;
                } else {
                    cv1 cv1Var = new cv1(l);
                    yd2Var.presentFragment(cv1Var, true);
                    if (e31.a(cv1Var)) {
                        if (!yd2Var.a1) {
                            if (!yd2Var.M && yd2Var.L) {
                                e31.C(user.first_name, cv1Var).j();
                                break;
                            }
                        } else if (yd2Var.L) {
                            String str = user.first_name;
                            d21 d21Var = new d21(cv1Var.getParentActivity(), cv1Var.Ca);
                            d21Var.h(R.raw.ic_admin, "Shield");
                            ck9.r("UserAddedAsAdminHint", null, 2131743415, new Object[]{str}, d21Var.b);
                            w21.g(cv1Var, d21Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                yd2Var.m0(false);
                break;
            default:
                if (yd2Var.r) {
                    long j = yd2Var.n;
                    hd[] hdVarArr = {new hd(3, null, yd2Var.getParentActivity())};
                    yd2Var.getMessagesController().q5(yd2Var.s, j, true, false, true, new xh0(hdVarArr, (byte) 4), new xh0(hdVarArr, (byte) 5));
                    hdVarArr[0].q(300L);
                }
                vd2 vd2Var2 = yd2Var.Y0;
                if (vd2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = yd2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!yd2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!yd2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    vd2Var2.b(i, tL_chatAdminRights, yd2Var.P, yd2Var.T);
                    yd2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
