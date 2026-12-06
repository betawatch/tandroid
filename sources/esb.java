// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class esb implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gsb b;

    public /* synthetic */ esb(gsb gsbVar, byte b) {
        this.a = b;
        this.b = gsbVar;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gsb gsbVar = this.b;
        switch (b) {
            case 0:
                gsbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gsbVar.getContext());
                String M0 = fg6.M0(2131743573, null);
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.U = M0;
                wdVar2.S = fg6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fg6.M0(2131751610, null), new esb(gsbVar, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                break;
            default:
                wd wdVar3 = new wd(3, null, gsbVar.getContext());
                wdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(gsbVar.d).sendRequest(deleteaccount, new xza(gsbVar, wdVar3, (byte) 12));
                wdVar3.show();
                break;
        }
    }
}
