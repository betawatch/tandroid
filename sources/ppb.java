// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppb implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rpb b;

    public /* synthetic */ ppb(rpb rpbVar, byte b) {
        this.a = b;
        this.b = rpbVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        rpb rpbVar = this.b;
        switch (b) {
            case 0:
                rpbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rpbVar.getContext());
                String M0 = ve6.M0(2131743623, null);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.U = M0;
                hdVar2.S = ve6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ve6.M0(2131751609, null), new ppb(rpbVar, (byte) 2));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                hd hdVar3 = new hd(3, null, rpbVar.getContext());
                hdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(rpbVar.d).sendRequest(deleteaccount, new fxa(rpbVar, hdVar3, (byte) 12));
                hdVar3.show();
                break;
        }
    }
}
