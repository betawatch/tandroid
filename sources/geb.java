// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class geb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ leb b;

    public /* synthetic */ geb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = lebVar.P1.d.getText().toString();
                lebVar.Z1 = ConnectionsManager.getInstance(lebVar.a).sendRequest(getwebpagepreview, new hv9(lebVar, (byte) 13));
                break;
            case 1:
                lebVar.X0();
                break;
            default:
                bw3 bw3Var = lebVar.P1;
                if (lebVar.isShowing()) {
                    bw3Var.d.requestFocus();
                    ol.F3(bw3Var.d);
                    break;
                }
                break;
        }
    }
}
