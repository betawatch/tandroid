// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s92 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca2 b;

    public /* synthetic */ s92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ca2Var.getParentActivity());
                String M0 = xd6.M0(R.string.AppName, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                byte b2 = 2;
                if (ca2Var.b0) {
                    idVar.U = hl.T2(xd6.a0("RevokeLinkAlertChannel", null, 2131745740, ca2Var.getMessagesController().N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
                } else {
                    idVar.U = hl.T2(xd6.a0("RevokeLinkAlert", null, 2131745741, ca2Var.getMessagesController().N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131745743, null), new x72(ca2Var, currentChannel, b2));
                ca2Var.showDialog(idVar);
                break;
            case 1:
                if (!ca2Var.W) {
                    ca2Var.W = true;
                    ca2Var.g0();
                    break;
                }
                break;
            case 2:
                if (ca2Var.W) {
                    if (!ca2Var.d0) {
                        ca2Var.e0();
                        break;
                    } else {
                        ca2Var.W = false;
                        ca2Var.g0();
                        break;
                    }
                }
                break;
            case 3:
                lm6 lm6Var = new lm6(ca2Var.a0, 0, 0L);
                lm6Var.l0(ca2Var.Z, ca2Var.m0);
                ca2Var.presentFragment(lm6Var);
                break;
            default:
                boolean z = !ca2Var.c0;
                ca2Var.c0 = z;
                ((tob) view).setChecked(z);
                break;
        }
    }
}
