// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqb b;

    public /* synthetic */ kqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = oqbVar.S1.d.getText().toString();
                oqbVar.c2 = ConnectionsManager.getInstance(oqbVar.a).sendRequest(getwebpagepreview, new u2a(oqbVar, (byte) 14));
                break;
            case 1:
                oqbVar.X0();
                break;
            default:
                nz3 nz3Var = oqbVar.S1;
                if (oqbVar.isShowing()) {
                    nz3Var.d.requestFocus();
                    cm.H3(nz3Var.d);
                    break;
                }
                break;
        }
    }
}
