// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                qzc qzcVar = lf2Var.w;
                if2 if2Var = lf2Var.b1;
                if (if2Var != null) {
                    if2Var.b(0, lf2Var.O ? lf2Var.Q : null, null, lf2Var.W);
                }
                Bundle m = du2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", lf2Var.x.id);
                if (!lf2Var.getMessagesController().C(m, lf2Var, null, null)) {
                    lf2Var.y0(false);
                    break;
                } else {
                    yv1 yv1Var = new yv1(m);
                    lf2Var.presentFragment(yv1Var, true);
                    if (u41.a(yv1Var)) {
                        if (!lf2Var.d1) {
                            if (!lf2Var.P && lf2Var.O) {
                                u41.C(qzcVar.first_name, yv1Var).j();
                                break;
                            }
                        } else if (lf2Var.O) {
                            String str = qzcVar.first_name;
                            u31 u31Var = new u31(yv1Var.getParentActivity(), yv1Var.Na);
                            u31Var.h(R.raw.ic_admin, "Shield");
                            g59.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, u31Var.b);
                            n41.g(yv1Var, u31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                lf2Var.w0(false);
                break;
            default:
                if (lf2Var.r) {
                    long j = lf2Var.n;
                    ze[] zeVarArr = {new ze(3, null, lf2Var.getParentActivity())};
                    lf2Var.getMessagesController().x5(lf2Var.s, j, true, false, true, new wj0(zeVarArr, (byte) 4), new wj0(zeVarArr, (byte) 5));
                    zeVarArr[0].r(300L);
                }
                if2 if2Var2 = lf2Var.b1;
                if (if2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!lf2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!lf2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    if2Var2.b(i, tL_chatAdminRights, lf2Var.S, lf2Var.W);
                    lf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
