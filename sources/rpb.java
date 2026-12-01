// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rpb implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpb b;

    public /* synthetic */ rpb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                tpbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tpbVar.getContext());
                String M0 = ue6.M0(2131743621, null);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.U = M0;
                hdVar2.S = ue6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ue6.M0(2131751609, null), new rpb(tpbVar, (byte) 2));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                hd hdVar3 = new hd(3, null, tpbVar.getContext());
                hdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(tpbVar.d).sendRequest(deleteaccount, new gxa(tpbVar, hdVar3, (byte) 12));
                hdVar3.show();
                break;
        }
    }
}
