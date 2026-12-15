// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jub implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lub b;

    public /* synthetic */ jub(lub lubVar, byte b) {
        this.a = b;
        this.b = lubVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lubVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lubVar.getContext());
                String M0 = fi6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = fi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fi6.M0(2131751611, null), new jub(lubVar, (byte) 2));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            default:
                de deVar3 = new de(3, null, lubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lubVar.d).sendRequest(deleteaccount, new q2b(lubVar, deVar3, (byte) 11));
                deVar3.show();
                break;
        }
    }
}
