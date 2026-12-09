// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                String M0 = kh6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                byte b2 = 2;
                if (tb2Var.b0) {
                    deVar.U = bm.V2(kh6.a0("RevokeLinkAlertChannel", null, 2131745684, tb2Var.getMessagesController().P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
                } else {
                    deVar.U = bm.V2(kh6.a0("RevokeLinkAlert", null, 2131745685, tb2Var.getMessagesController().P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131745687, null), new n92(tb2Var, currentChannel, b2));
                tb2Var.showDialog(deVar);
                break;
            case 1:
                if (!tb2Var.W) {
                    tb2Var.W = true;
                    tb2Var.h0();
                    break;
                }
                break;
            case 2:
                if (tb2Var.W) {
                    if (!tb2Var.d0) {
                        tb2Var.f0();
                        break;
                    } else {
                        tb2Var.W = false;
                        tb2Var.h0();
                        break;
                    }
                }
                break;
            case 3:
                aq6 aq6Var = new aq6(tb2Var.a0, 0, 0L);
                aq6Var.m0(tb2Var.Z, tb2Var.m0);
                tb2Var.presentFragment(aq6Var);
                break;
            default:
                boolean z = !tb2Var.c0;
                tb2Var.c0 = z;
                ((ktb) view).setChecked(z);
                break;
        }
    }
}
