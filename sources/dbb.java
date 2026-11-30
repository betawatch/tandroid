// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbb b;

    public /* synthetic */ dbb(hbb hbbVar, byte b) {
        this.a = b;
        this.b = hbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hbb hbbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = hbbVar.T1.d.getText().toString();
                hbbVar.d2 = ConnectionsManager.getInstance(hbbVar.a).sendRequest(getwebpagepreview, new is9(hbbVar, (byte) 13));
                break;
            case 1:
                hbbVar.d1();
                break;
            default:
                ju3 ju3Var = hbbVar.T1;
                if (hbbVar.isShowing()) {
                    ju3Var.d.requestFocus();
                    gl.F3(ju3Var.d);
                    break;
                }
                break;
        }
    }
}
