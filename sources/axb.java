// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class axb implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxb b;

    public /* synthetic */ axb(cxb cxbVar, byte b) {
        this.a = b;
        this.b = cxbVar;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        cxb cxbVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cxbVar.getContext());
                String M0 = wi6.M0(2131743453, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = wi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(wi6.M0(2131751608, null), new axb(cxbVar, (byte) 2));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                cxbVar.a();
                break;
            default:
                de deVar3 = new de(3, null, cxbVar.getContext());
                deVar3.j0 = false;
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Decline ToS update";
                ConnectionsManager.getInstance(cxbVar.e).sendRequest(tLMethod_account_deleteAccount_layer142, new nwa(cxbVar, deVar3, (byte) 16));
                deVar3.show();
                break;
        }
    }
}
