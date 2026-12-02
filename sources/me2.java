// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;

    public /* synthetic */ me2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te2 te2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = te2Var.w;
                qe2 qe2Var = te2Var.Y0;
                if (qe2Var != null) {
                    qe2Var.b(0, te2Var.L ? te2Var.N : null, null, te2Var.T);
                }
                Bundle l = et2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", te2Var.x.id);
                if (!te2Var.getMessagesController().C(l, te2Var, null, null)) {
                    te2Var.q0(false);
                    break;
                } else {
                    ov1 ov1Var = new ov1(l);
                    te2Var.presentFragment(ov1Var, true);
                    if (p31.a(ov1Var)) {
                        if (!te2Var.a1) {
                            if (!te2Var.M && te2Var.L) {
                                p31.C(user.first_name, ov1Var).j();
                                break;
                            }
                        } else if (te2Var.L) {
                            String str = user.first_name;
                            o21 o21Var = new o21(ov1Var.getParentActivity(), ov1Var.Da);
                            o21Var.h(R.raw.ic_admin, "Shield");
                            nm9.q("UserAddedAsAdminHint", null, 2131743410, new Object[]{str}, o21Var.b);
                            h31.g(ov1Var, o21Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                te2Var.o0(false);
                break;
            default:
                if (te2Var.r) {
                    long j = te2Var.n;
                    hd[] hdVarArr = {new hd(3, null, te2Var.getParentActivity())};
                    te2Var.getMessagesController().q5(te2Var.s, j, true, false, true, new hi0(hdVarArr, (byte) 4), new hi0(hdVarArr, (byte) 5));
                    hdVarArr[0].q(300L);
                }
                qe2 qe2Var2 = te2Var.Y0;
                if (qe2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = te2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!te2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!te2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    qe2Var2.b(i, tL_chatAdminRights, te2Var.P, te2Var.T);
                    te2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
