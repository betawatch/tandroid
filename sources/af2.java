// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf2 b;

    public /* synthetic */ af2(hf2 hf2Var, byte b) {
        this.a = b;
        this.b = hf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hf2 hf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = hf2Var.w;
                ef2 ef2Var = hf2Var.Y0;
                if (ef2Var != null) {
                    ef2Var.b(0, hf2Var.L ? hf2Var.N : null, null, hf2Var.T);
                }
                Bundle k = zt2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", hf2Var.x.id);
                if (!hf2Var.getMessagesController().C(k, hf2Var, null, null)) {
                    hf2Var.q0(false);
                    break;
                } else {
                    cw1 cw1Var = new cw1(k);
                    hf2Var.presentFragment(cw1Var, true);
                    if (c41.a(cw1Var)) {
                        if (!hf2Var.a1) {
                            if (!hf2Var.M && hf2Var.L) {
                                c41.C(user.first_name, cw1Var).j();
                                break;
                            }
                        } else if (hf2Var.L) {
                            String str = user.first_name;
                            b31 b31Var = new b31(cw1Var.getParentActivity(), cw1Var.Da);
                            b31Var.h(R.raw.ic_admin, "Shield");
                            ep9.q("UserAddedAsAdminHint", null, 2131743406, new Object[]{str}, b31Var.b);
                            u31.g(cw1Var, b31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                hf2Var.o0(false);
                break;
            default:
                if (hf2Var.r) {
                    long j = hf2Var.n;
                    qd[] qdVarArr = {new qd(3, null, hf2Var.getParentActivity())};
                    hf2Var.getMessagesController().r5(hf2Var.s, j, true, false, true, new vi0(qdVarArr, (byte) 4), new vi0(qdVarArr, (byte) 5));
                    qdVarArr[0].q(300L);
                }
                ef2 ef2Var2 = hf2Var.Y0;
                if (ef2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = hf2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!hf2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!hf2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    ef2Var2.b(i, tL_chatAdminRights, hf2Var.P, hf2Var.T);
                    hf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
