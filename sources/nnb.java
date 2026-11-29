// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nnb implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnb b;

    public /* synthetic */ nnb(pnb pnbVar, byte b) {
        this.a = b;
        this.b = pnbVar;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        pnb pnbVar = this.b;
        switch (b) {
            case 0:
                pnbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pnbVar.getContext());
                String M0 = nd6.M0(2131743599, null);
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.U = M0;
                ieVar2.S = nd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(nd6.M0(2131751585, null), new nnb(pnbVar, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.o();
                break;
            default:
                ie ieVar3 = new ie(3, null, pnbVar.getContext());
                ieVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(pnbVar.d).sendRequest(deleteaccount, new dva(pnbVar, ieVar3, (byte) 12));
                ieVar3.show();
                break;
        }
    }
}
