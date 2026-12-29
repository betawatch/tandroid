// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf2 b;

    public /* synthetic */ ff2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mf2 mf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                k2d k2dVar = mf2Var.w;
                jf2 jf2Var = mf2Var.b1;
                if (jf2Var != null) {
                    jf2Var.b(0, mf2Var.O ? mf2Var.Q : null, null, mf2Var.W);
                }
                Bundle m = eu2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", mf2Var.x.id);
                if (!mf2Var.getMessagesController().C(m, mf2Var, null, null)) {
                    mf2Var.y0(false);
                    break;
                } else {
                    yv1 yv1Var = new yv1(m);
                    mf2Var.presentFragment(yv1Var, true);
                    if (v41.a(yv1Var)) {
                        if (!mf2Var.d1) {
                            if (!mf2Var.P && mf2Var.O) {
                                v41.C(k2dVar.first_name, yv1Var).j();
                                break;
                            }
                        } else if (mf2Var.O) {
                            String str = k2dVar.first_name;
                            v31 v31Var = new v31(yv1Var.getParentActivity(), yv1Var.Na);
                            v31Var.h(R.raw.ic_admin, "Shield");
                            y69.q("UserAddedAsAdminHint", null, 2131743183, new Object[]{str}, v31Var.b);
                            o41.g(yv1Var, v31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                mf2Var.w0(false);
                break;
            default:
                if (mf2Var.r) {
                    long j = mf2Var.n;
                    ze[] zeVarArr = {new ze(3, null, mf2Var.getParentActivity())};
                    mf2Var.getMessagesController().v5(mf2Var.s, j, true, false, true, new wj0(zeVarArr, (byte) 4), new wj0(zeVarArr, (byte) 5));
                    zeVarArr[0].r(300L);
                }
                jf2 jf2Var2 = mf2Var.b1;
                if (jf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = mf2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!mf2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!mf2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    jf2Var2.b(i, tL_chatAdminRights, mf2Var.S, mf2Var.W);
                    mf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
