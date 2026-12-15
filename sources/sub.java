// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sub implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ sub(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uubVar.getContext());
                String M0 = ii6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = ii6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ii6.M0(2131751611, null), new sub(uubVar, (byte) 2));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            default:
                de deVar3 = new de(3, null, uubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(uubVar.d).sendRequest(deleteaccount, new u2b(uubVar, deVar3, (byte) 11));
                deVar3.show();
                break;
        }
    }
}
