// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ od2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yd2Var.getParentActivity());
                String M0 = xo6.M0(R.string.AppName, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                byte b2 = 2;
                if (yd2Var.e0) {
                    efVar.X = cn.W2(xo6.a0("RevokeLinkAlertChannel", null, 2131745579, yd2Var.getMessagesController().S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
                } else {
                    efVar.X = cn.W2(xo6.a0("RevokeLinkAlert", null, 2131745580, yd2Var.getMessagesController().S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131745582, null), new lb2(yd2Var, currentChannel, b2));
                yd2Var.showDialog(efVar);
                break;
            case 1:
                if (!yd2Var.Z) {
                    yd2Var.Z = true;
                    yd2Var.p0();
                    break;
                }
                break;
            case 2:
                if (yd2Var.Z) {
                    if (!yd2Var.g0) {
                        yd2Var.n0();
                        break;
                    } else {
                        yd2Var.Z = false;
                        yd2Var.p0();
                        break;
                    }
                }
                break;
            case 3:
                qx6 qx6Var = new qx6(yd2Var.d0, 0, 0L);
                qx6Var.t0(yd2Var.c0, yd2Var.p0);
                yd2Var.presentFragment(qx6Var);
                break;
            default:
                boolean z = !yd2Var.f0;
                yd2Var.f0 = z;
                ((g5c) view).setChecked(z);
                break;
        }
    }
}
