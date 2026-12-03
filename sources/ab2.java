// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb2 b;

    public /* synthetic */ ab2(kb2 kb2Var, byte b) {
        this.a = b;
        this.b = kb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kb2 kb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kb2Var.getParentActivity());
                String M0 = qf6.M0(R.string.AppName, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                byte b2 = 2;
                if (kb2Var.b0) {
                    qdVar.U = pl.U2(qf6.a0("RevokeLinkAlertChannel", null, 2131745733, kb2Var.getMessagesController().P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
                } else {
                    qdVar.U = pl.U2(qf6.a0("RevokeLinkAlert", null, 2131745734, kb2Var.getMessagesController().P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131745736, null), new f92(kb2Var, currentChannel, b2));
                kb2Var.showDialog(qdVar);
                break;
            case 1:
                if (!kb2Var.W) {
                    kb2Var.W = true;
                    kb2Var.h0();
                    break;
                }
                break;
            case 2:
                if (kb2Var.W) {
                    if (!kb2Var.d0) {
                        kb2Var.f0();
                        break;
                    } else {
                        kb2Var.W = false;
                        kb2Var.h0();
                        break;
                    }
                }
                break;
            case 3:
                do6 do6Var = new do6(kb2Var.a0, 0, 0L);
                do6Var.m0(kb2Var.Z, kb2Var.m0);
                kb2Var.presentFragment(do6Var);
                break;
            default:
                boolean z = !kb2Var.c0;
                kb2Var.c0 = z;
                ((uqb) view).setChecked(z);
                break;
        }
    }
}
