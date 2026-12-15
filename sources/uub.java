// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uub implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wub b;

    public /* synthetic */ uub(wub wubVar, byte b) {
        this.a = b;
        this.b = wubVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        wub wubVar = this.b;
        switch (b) {
            case 0:
                wubVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wubVar.getContext());
                String M0 = ki6.M0(2131743534, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.U = M0;
                deVar2.S = ki6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ki6.M0(2131751611, null), new uub(wubVar, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            default:
                de deVar3 = new de(3, null, wubVar.getContext());
                deVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(wubVar.d).sendRequest(deleteaccount, new w2b(wubVar, deVar3, (byte) 11));
                deVar3.show();
                break;
        }
    }
}
