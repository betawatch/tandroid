// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa2 b;

    public /* synthetic */ ma2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((jb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wa2Var.getParentActivity());
                String M0 = ue6.M0(R.string.AppName, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                byte b2 = 2;
                if (wa2Var.b0) {
                    hdVar.U = gl.T2(ue6.a0("RevokeLinkAlertChannel", null, 2131745738, wa2Var.getMessagesController().N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
                } else {
                    hdVar.U = gl.T2(ue6.a0("RevokeLinkAlert", null, 2131745739, wa2Var.getMessagesController().N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131745741, null), new r82(wa2Var, currentChannel, b2));
                wa2Var.showDialog(hdVar);
                break;
            case 1:
                if (!wa2Var.W) {
                    wa2Var.W = true;
                    wa2Var.h0();
                    break;
                }
                break;
            case 2:
                if (wa2Var.W) {
                    if (!wa2Var.d0) {
                        wa2Var.f0();
                        break;
                    } else {
                        wa2Var.W = false;
                        wa2Var.h0();
                        break;
                    }
                }
                break;
            case 3:
                in6 in6Var = new in6(wa2Var.a0, 0, 0L);
                in6Var.m0(wa2Var.Z, wa2Var.m0);
                wa2Var.presentFragment(in6Var);
                break;
            default:
                boolean z = !wa2Var.c0;
                wa2Var.c0 = z;
                ((bqb) view).setChecked(z);
                break;
        }
    }
}
