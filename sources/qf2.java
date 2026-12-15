// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ qf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf2 xf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = xf2Var.w;
                uf2 uf2Var = xf2Var.Y0;
                if (uf2Var != null) {
                    uf2Var.b(0, xf2Var.L ? xf2Var.N : null, null, xf2Var.T);
                }
                Bundle j = zu2.j("scrollToTopOnResume", true);
                j.putLong("chat_id", xf2Var.x.id);
                if (!xf2Var.getMessagesController().C(j, xf2Var, null, null)) {
                    xf2Var.r0(false);
                    break;
                } else {
                    gw1 gw1Var = new gw1(j);
                    xf2Var.presentFragment(gw1Var, true);
                    if (m41.a(gw1Var)) {
                        if (!xf2Var.a1) {
                            if (!xf2Var.M && xf2Var.L) {
                                m41.C(user.first_name, gw1Var).j();
                                break;
                            }
                        } else if (xf2Var.L) {
                            String str = user.first_name;
                            l31 l31Var = new l31(gw1Var.getParentActivity(), gw1Var.Ga);
                            l31Var.h(R.raw.ic_admin, "Shield");
                            ms9.q("UserAddedAsAdminHint", null, 2131743326, new Object[]{str}, l31Var.b);
                            e41.g(gw1Var, l31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                xf2Var.p0(false);
                break;
            default:
                if (xf2Var.r) {
                    long j2 = xf2Var.n;
                    de[] deVarArr = {new de(3, null, xf2Var.getParentActivity())};
                    xf2Var.getMessagesController().r5(xf2Var.s, j2, true, false, true, new gj0(deVarArr, (byte) 4), new gj0(deVarArr, (byte) 5));
                    deVarArr[0].r(300L);
                }
                uf2 uf2Var2 = xf2Var.Y0;
                if (uf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = xf2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!xf2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!xf2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    uf2Var2.b(i, tL_chatAdminRights, xf2Var.P, xf2Var.T);
                    xf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
