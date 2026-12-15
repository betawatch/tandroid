// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sib b;

    public /* synthetic */ oib(sib sibVar, byte b) {
        this.a = b;
        this.b = sibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sib sibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = sibVar.P1.d.getText().toString();
                sibVar.Z1 = ConnectionsManager.getInstance(sibVar.a).sendRequest(getwebpagepreview, new uv9(sibVar, (byte) 14));
                break;
            case 1:
                sibVar.X0();
                break;
            default:
                zw3 zw3Var = sibVar.P1;
                if (sibVar.isShowing()) {
                    zw3Var.d.requestFocus();
                    bm.H3(zw3Var.d);
                    break;
                }
                break;
        }
    }
}
