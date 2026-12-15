// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub2 b;

    public /* synthetic */ kb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ub2Var.getParentActivity());
                String M0 = fi6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                byte b2 = 2;
                if (ub2Var.b0) {
                    deVar.U = bm.V2(fi6.a0("RevokeLinkAlertChannel", null, 2131745660, ub2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                } else {
                    deVar.U = bm.V2(fi6.a0("RevokeLinkAlert", null, 2131745661, ub2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131745663, null), new l92(ub2Var, currentChannel, b2));
                ub2Var.showDialog(deVar);
                break;
            case 1:
                if (!ub2Var.W) {
                    ub2Var.W = true;
                    ub2Var.i0();
                    break;
                }
                break;
            case 2:
                if (ub2Var.W) {
                    if (!ub2Var.d0) {
                        ub2Var.g0();
                        break;
                    } else {
                        ub2Var.W = false;
                        ub2Var.i0();
                        break;
                    }
                }
                break;
            case 3:
                tq6 tq6Var = new tq6(ub2Var.a0, 0, 0L);
                tq6Var.n0(ub2Var.Z, ub2Var.m0);
                ub2Var.presentFragment(tq6Var);
                break;
            default:
                boolean z = !ub2Var.c0;
                ub2Var.c0 = z;
                ((tub) view).setChecked(z);
                break;
        }
    }
}
