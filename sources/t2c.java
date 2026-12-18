// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t2c implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v2c b;

    public /* synthetic */ t2c(v2c v2cVar, byte b) {
        this.a = b;
        this.b = v2cVar;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v2cVar.getContext());
                String M0 = on6.M0(2131743498, null);
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.X = M0;
                eeVar2.V = on6.M0(R.string.AppName, null);
                alertDialog$Builder.j(on6.M0(2131751611, null), new t2c(v2cVar, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                v2cVar.a();
                break;
            default:
                ee eeVar3 = new ee(3, null, v2cVar.getContext());
                eeVar3.m0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(v2cVar.e).sendRequest(deleteaccount, new x9b(v2cVar, eeVar3, (byte) 12));
                eeVar3.show();
                break;
        }
    }
}
