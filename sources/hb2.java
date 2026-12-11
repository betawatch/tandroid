// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb2 b;

    public /* synthetic */ hb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((mb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rb2Var.getParentActivity());
                String M0 = jh6.M0(R.string.AppName, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                byte b2 = 2;
                if (rb2Var.b0) {
                    ceVar.U = am.V2(jh6.a0("RevokeLinkAlertChannel", null, 2131745676, rb2Var.getMessagesController().P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
                } else {
                    ceVar.U = am.V2(jh6.a0("RevokeLinkAlert", null, 2131745677, rb2Var.getMessagesController().P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131745679, null), new l92(rb2Var, currentChannel, b2));
                rb2Var.showDialog(ceVar);
                break;
            case 1:
                if (!rb2Var.W) {
                    rb2Var.W = true;
                    rb2Var.i0();
                    break;
                }
                break;
            case 2:
                if (rb2Var.W) {
                    if (!rb2Var.d0) {
                        rb2Var.g0();
                        break;
                    } else {
                        rb2Var.W = false;
                        rb2Var.i0();
                        break;
                    }
                }
                break;
            case 3:
                zp6 zp6Var = new zp6(rb2Var.a0, 0, 0L);
                zp6Var.n0(rb2Var.Z, rb2Var.m0);
                rb2Var.presentFragment(zp6Var);
                break;
            default:
                boolean z = !rb2Var.c0;
                rb2Var.c0 = z;
                ((ftb) view).setChecked(z);
                break;
        }
    }
}
