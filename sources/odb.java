// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class odb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tdb b;

    public /* synthetic */ odb(tdb tdbVar, byte b) {
        this.a = b;
        this.b = tdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tdb tdbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = tdbVar.P1.d.getText().toString();
                tdbVar.Z1 = ConnectionsManager.getInstance(tdbVar.a).sendRequest(getwebpagepreview, new su9(tdbVar, (byte) 13));
                break;
            case 1:
                tdbVar.X0();
                break;
            default:
                hv3 hv3Var = tdbVar.P1;
                if (tdbVar.isShowing()) {
                    hv3Var.d.requestFocus();
                    gl.F3(hv3Var.d);
                    break;
                }
                break;
        }
    }
}
