// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd2 b;

    public /* synthetic */ ad2(hd2 hd2Var, byte b) {
        this.a = b;
        this.b = hd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd2 hd2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                w8d w8dVar = hd2Var.w;
                ed2 ed2Var = hd2Var.b1;
                if (ed2Var != null) {
                    ed2Var.o(0, hd2Var.O ? hd2Var.Q : null, null, hd2Var.W);
                }
                Bundle m = sr2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", hd2Var.x.id);
                if (!hd2Var.getMessagesController().C(m, hd2Var, null, null)) {
                    hd2Var.y0(false);
                    break;
                } else {
                    ku1 ku1Var = new ku1(m);
                    hd2Var.presentFragment(ku1Var, true);
                    if (d41.a(ku1Var)) {
                        if (!hd2Var.d1) {
                            if (!hd2Var.P && hd2Var.O) {
                                d41.C(w8dVar.first_name, ku1Var).j();
                                break;
                            }
                        } else if (hd2Var.O) {
                            String str = w8dVar.first_name;
                            e31 e31Var = new e31(ku1Var.getParentActivity(), ku1Var.Na);
                            e31Var.h(R.raw.ic_admin, "Shield");
                            s98.p("UserAddedAsAdminHint", null, 2131743119, new Object[]{str}, e31Var.b);
                            w31.g(ku1Var, e31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                hd2Var.w0(false);
                break;
            default:
                if (hd2Var.r) {
                    long j = hd2Var.n;
                    bf[] bfVarArr = {new bf(3, null, hd2Var.getParentActivity())};
                    hd2Var.getMessagesController().v5(hd2Var.s, j, true, false, true, new pj0(bfVarArr, (byte) 4), new pj0(bfVarArr, (byte) 5));
                    bfVarArr[0].r(300L);
                }
                ed2 ed2Var2 = hd2Var.b1;
                if (ed2Var2 != null) {
                    klb klbVar = hd2Var.Q;
                    if (!klbVar.change_info && !klbVar.post_messages && !klbVar.manage_direct_messages && !klbVar.manage_welcome_messages && !klbVar.edit_messages && !klbVar.delete_messages && !klbVar.ban_users && !klbVar.invite_users && ((!hd2Var.K || !klbVar.manage_topics) && !klbVar.pin_messages && !klbVar.manage_ranks && !klbVar.add_admins && !klbVar.anonymous && !klbVar.manage_call && ((!hd2Var.I || (!klbVar.post_stories && !klbVar.edit_stories && !klbVar.delete_stories)) && !klbVar.other))) {
                        i = 0;
                    }
                    ed2Var2.o(i, klbVar, hd2Var.S, hd2Var.W);
                    hd2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
