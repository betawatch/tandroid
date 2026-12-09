// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class if2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf2 b;

    public /* synthetic */ if2(pf2 pf2Var, byte b) {
        this.a = b;
        this.b = pf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pf2 pf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = pf2Var.w;
                mf2 mf2Var = pf2Var.Y0;
                if (mf2Var != null) {
                    mf2Var.b(0, pf2Var.L ? pf2Var.N : null, null, pf2Var.T);
                }
                Bundle k = lu2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", pf2Var.x.id);
                if (!pf2Var.getMessagesController().C(k, pf2Var, null, null)) {
                    pf2Var.q0(false);
                    break;
                } else {
                    kw1 kw1Var = new kw1(k);
                    pf2Var.presentFragment(kw1Var, true);
                    if (m41.a(kw1Var)) {
                        if (!pf2Var.a1) {
                            if (!pf2Var.M && pf2Var.L) {
                                m41.C(user.first_name, kw1Var).j();
                                break;
                            }
                        } else if (pf2Var.L) {
                            String str = user.first_name;
                            l31 l31Var = new l31(kw1Var.getParentActivity(), kw1Var.Da);
                            l31Var.h(R.raw.ic_admin, "Shield");
                            op9.r("UserAddedAsAdminHint", null, 2131743356, new Object[]{str}, l31Var.b);
                            e41.g(kw1Var, l31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                pf2Var.o0(false);
                break;
            default:
                if (pf2Var.r) {
                    long j = pf2Var.n;
                    de[] deVarArr = {new de(3, null, pf2Var.getParentActivity())};
                    pf2Var.getMessagesController().r5(pf2Var.s, j, true, false, true, new fj0(deVarArr, (byte) 4), new fj0(deVarArr, (byte) 5));
                    deVarArr[0].r(300L);
                }
                mf2 mf2Var2 = pf2Var.Y0;
                if (mf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = pf2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!pf2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!pf2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    mf2Var2.b(i, tL_chatAdminRights, pf2Var.P, pf2Var.T);
                    pf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
