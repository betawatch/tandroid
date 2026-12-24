// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb2 b;

    public /* synthetic */ jb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tb2Var.getParentActivity());
                String M0 = wi6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                byte b2 = 2;
                if (tb2Var.b0) {
                    deVar.U = bm.W2(wi6.a0("RevokeLinkAlertChannel", null, 2131745610, tb2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                } else {
                    deVar.U = bm.W2(wi6.a0("RevokeLinkAlert", null, 2131745611, tb2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131745613, null), new g92(tb2Var, currentChannel, b2));
                tb2Var.showDialog(deVar);
                break;
            case 1:
                if (!tb2Var.W) {
                    tb2Var.W = true;
                    tb2Var.i0();
                    break;
                }
                break;
            case 2:
                if (tb2Var.W) {
                    if (!tb2Var.d0) {
                        tb2Var.g0();
                        break;
                    } else {
                        tb2Var.W = false;
                        tb2Var.i0();
                        break;
                    }
                }
                break;
            case 3:
                or6 or6Var = new or6(tb2Var.a0, 0, 0L);
                or6Var.m0(tb2Var.Z, tb2Var.m0);
                tb2Var.presentFragment(or6Var);
                break;
            default:
                boolean z = !tb2Var.c0;
                tb2Var.c0 = z;
                ((kxb) view).setChecked(z);
                break;
        }
    }
}
