// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class atb implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ctb b;

    public /* synthetic */ atb(ctb ctbVar, byte b) {
        this.a = b;
        this.b = ctbVar;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        ctb ctbVar = this.b;
        switch (b) {
            case 0:
                ctbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ctbVar.getContext());
                String M0 = kh6.M0(2131743564, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = kh6.M0(R.string.AppName, null);
                alertDialog$Builder.j(kh6.M0(2131751610, null), new atb(ctbVar, (byte) 2));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                break;
            default:
                de deVar3 = new de(3, null, ctbVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(ctbVar.d).sendRequest(deleteaccount, new u0b(ctbVar, deVar3, (byte) 12));
                deVar3.show();
                break;
        }
    }
}
