// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lib b;

    public /* synthetic */ hib(lib libVar, byte b) {
        this.a = b;
        this.b = libVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lib libVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = libVar.P1.d.getText().toString();
                libVar.Z1 = ConnectionsManager.getInstance(libVar.a).sendRequest(getwebpagepreview, new rv9(libVar, (byte) 14));
                break;
            case 1:
                libVar.X0();
                break;
            default:
                xw3 xw3Var = libVar.P1;
                if (libVar.isShowing()) {
                    xw3Var.d.requestFocus();
                    bm.H3(xw3Var.d);
                    break;
                }
                break;
        }
    }
}
