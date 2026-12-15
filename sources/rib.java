// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vib b;

    public /* synthetic */ rib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = vibVar.P1.d.getText().toString();
                vibVar.Z1 = ConnectionsManager.getInstance(vibVar.a).sendRequest(getwebpagepreview, new vv9(vibVar, (byte) 14));
                break;
            case 1:
                vibVar.X0();
                break;
            default:
                ax3 ax3Var = vibVar.P1;
                if (vibVar.isShowing()) {
                    ax3Var.d.requestFocus();
                    bm.H3(ax3Var.d);
                    break;
                }
                break;
        }
    }
}
