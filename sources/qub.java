// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qub implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sub b;

    public /* synthetic */ qub(sub subVar, byte b) {
        this.a = b;
        this.b = subVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        sub subVar = this.b;
        switch (b) {
            case 0:
                subVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(subVar.getContext());
                String M0 = hi6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = hi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(hi6.M0(2131751611, null), new qub(subVar, (byte) 2));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            default:
                de deVar3 = new de(3, null, subVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(subVar.d).sendRequest(deleteaccount, new t2b(subVar, deVar3, (byte) 11));
                deVar3.show();
                break;
        }
    }
}
