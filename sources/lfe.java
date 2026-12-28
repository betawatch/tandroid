// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfe implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfe b;

    public /* synthetic */ lfe(nfe nfeVar, byte b) {
        this.a = b;
        this.b = nfeVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        nfe nfeVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nfeVar.getContext());
                String M0 = ki6.M0(2131743425, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.X = M0;
                zeVar2.V = ki6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ki6.M0(2131751575, null), new lfe(nfeVar, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                nfeVar.a();
                break;
            default:
                ze zeVar3 = new ze(3, null, nfeVar.getContext());
                zeVar3.m0 = false;
                dkd dkdVar = new dkd();
                dkdVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(nfeVar.e).sendRequest(dkdVar, new ata(nfeVar, zeVar3, (byte) 15));
                zeVar3.show();
                break;
        }
    }
}
