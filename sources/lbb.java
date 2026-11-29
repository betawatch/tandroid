// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pbb b;

    public /* synthetic */ lbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = pbbVar.T1.d.getText().toString();
                pbbVar.d2 = ConnectionsManager.getInstance(pbbVar.a).sendRequest(getwebpagepreview, new qs9(pbbVar, (byte) 13));
                break;
            case 1:
                pbbVar.d1();
                break;
            default:
                iv3 iv3Var = pbbVar.T1;
                if (pbbVar.isShowing()) {
                    iv3Var.d.requestFocus();
                    hm.E3(iv3Var.d);
                    break;
                }
                break;
        }
    }
}
