// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd2 b;

    public /* synthetic */ gd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pd2Var.getParentActivity());
                String M0 = oo6.M0(R.string.AppName, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                byte b2 = 2;
                if (pd2Var.e0) {
                    dfVar.X = an.X2(oo6.a0("RevokeLinkAlertChannel", null, 2131745582, pd2Var.getMessagesController().S2 + "/" + xg2.K(currentChannel, false), currentChannel.title));
                } else {
                    dfVar.X = an.X2(oo6.a0("RevokeLinkAlert", null, 2131745583, pd2Var.getMessagesController().S2 + "/" + xg2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131745585, null), new db2(pd2Var, currentChannel, b2));
                pd2Var.showDialog(dfVar);
                break;
            case 1:
                if (!pd2Var.Z) {
                    pd2Var.Z = true;
                    pd2Var.q0();
                    break;
                }
                break;
            case 2:
                if (pd2Var.Z) {
                    if (!pd2Var.g0) {
                        pd2Var.o0();
                        break;
                    } else {
                        pd2Var.Z = false;
                        pd2Var.q0();
                        break;
                    }
                }
                break;
            case 3:
                hx6 hx6Var = new hx6(pd2Var.d0, 0, 0L);
                hx6Var.u0(pd2Var.c0, pd2Var.p0);
                pd2Var.presentFragment(hx6Var);
                break;
            default:
                boolean z = !pd2Var.f0;
                pd2Var.f0 = z;
                ((cnd) view).setChecked(z);
                break;
        }
    }
}
