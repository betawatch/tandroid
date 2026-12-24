// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4c implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4c b;

    public /* synthetic */ u4c(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w4cVar.getContext());
                String M0 = xo6.M0(2131743422, null);
                ef efVar2 = alertDialog$Builder.a;
                efVar2.X = M0;
                efVar2.V = xo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xo6.M0(2131751575, null), new u4c(w4cVar, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                w4cVar.a();
                break;
            default:
                ef efVar3 = new ef(3, null, w4cVar.getContext());
                efVar3.m0 = false;
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Decline ToS update";
                ConnectionsManager.getInstance(w4cVar.e).sendRequest(tLMethod_account_deleteAccount_layer142, new f4b(w4cVar, efVar3, (byte) 16));
                efVar3.show();
                break;
        }
    }
}
