// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;

    public /* synthetic */ mh2(th2 th2Var, byte b) {
        this.a = b;
        this.b = th2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th2 th2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = th2Var.w;
                qh2 qh2Var = th2Var.b1;
                if (qh2Var != null) {
                    qh2Var.b(0, th2Var.O ? th2Var.Q : null, null, th2Var.W);
                }
                Bundle m = rw2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", th2Var.x.id);
                if (!th2Var.getMessagesController().C(m, th2Var, null, null)) {
                    th2Var.y0(false);
                    break;
                } else {
                    qx1 qx1Var = new qx1(m);
                    th2Var.presentFragment(qx1Var, true);
                    if (w51.a(qx1Var)) {
                        if (!th2Var.d1) {
                            if (!th2Var.P && th2Var.O) {
                                w51.C(user.first_name, qx1Var).j();
                                break;
                            }
                        } else if (th2Var.O) {
                            String str = user.first_name;
                            w41 w41Var = new w41(qx1Var.getParentActivity(), qx1Var.Na);
                            w41Var.h(R.raw.ic_admin, "Shield");
                            dd9.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, w41Var.b);
                            p51.g(qx1Var, w41Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                th2Var.w0(false);
                break;
            default:
                if (th2Var.r) {
                    long j = th2Var.n;
                    df[] dfVarArr = {new df(3, null, th2Var.getParentActivity())};
                    th2Var.getMessagesController().x5(th2Var.s, j, true, false, true, new pk0(dfVarArr, (byte) 4), new pk0(dfVarArr, (byte) 5));
                    dfVarArr[0].r(300L);
                }
                qh2 qh2Var2 = th2Var.b1;
                if (qh2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = th2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!th2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!th2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    qh2Var2.b(i, tL_chatAdminRights, th2Var.S, th2Var.W);
                    th2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
