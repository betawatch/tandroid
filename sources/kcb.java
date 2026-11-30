// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ocb b;

    public /* synthetic */ kcb(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = ocbVar.T1.d.getText().toString();
                ocbVar.d2 = ConnectionsManager.getInstance(ocbVar.a).sendRequest(getwebpagepreview, new pt9(ocbVar, (byte) 13));
                break;
            case 1:
                ocbVar.d1();
                break;
            default:
                nu3 nu3Var = ocbVar.T1;
                if (ocbVar.isShowing()) {
                    nu3Var.d.requestFocus();
                    hl.F3(nu3Var.d);
                    break;
                }
                break;
        }
    }
}
