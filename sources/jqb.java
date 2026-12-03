// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jqb implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lqb b;

    public /* synthetic */ jqb(lqb lqbVar, byte b) {
        this.a = b;
        this.b = lqbVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        lqb lqbVar = this.b;
        switch (b) {
            case 0:
                lqbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lqbVar.getContext());
                String M0 = of6.M0(2131743617, null);
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.U = M0;
                pdVar2.S = of6.M0(R.string.AppName, null);
                alertDialog$Builder.j(of6.M0(2131751609, null), new jqb(lqbVar, (byte) 2));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                pd pdVar3 = new pd(3, null, lqbVar.getContext());
                pdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lqbVar.d).sendRequest(deleteaccount, new yxa(lqbVar, pdVar3, (byte) 12));
                pdVar3.show();
                break;
        }
    }
}
