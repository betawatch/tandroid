// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xib b;

    public /* synthetic */ tib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = xibVar.P1.d.getText().toString();
                xibVar.Z1 = ConnectionsManager.getInstance(xibVar.a).sendRequest(getwebpagepreview, new xv9(xibVar, (byte) 14));
                break;
            case 1:
                xibVar.X0();
                break;
            default:
                ax3 ax3Var = xibVar.P1;
                if (xibVar.isShowing()) {
                    ax3Var.d.requestFocus();
                    bm.H3(ax3Var.d);
                    break;
                }
                break;
        }
    }
}
