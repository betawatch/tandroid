// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rdb b;

    public /* synthetic */ ndb(rdb rdbVar, byte b) {
        this.a = b;
        this.b = rdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rdb rdbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = rdbVar.P1.d.getText().toString();
                rdbVar.Z1 = ConnectionsManager.getInstance(rdbVar.a).sendRequest(getwebpagepreview, new ru9(rdbVar, (byte) 13));
                break;
            case 1:
                rdbVar.X0();
                break;
            default:
                iv3 iv3Var = rdbVar.P1;
                if (rdbVar.isShowing()) {
                    iv3Var.d.requestFocus();
                    gl.F3(iv3Var.d);
                    break;
                }
                break;
        }
    }
}
