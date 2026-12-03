// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class heb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ heb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = mebVar.P1.d.getText().toString();
                mebVar.Z1 = ConnectionsManager.getInstance(mebVar.a).sendRequest(getwebpagepreview, new iv9(mebVar, (byte) 13));
                break;
            case 1:
                mebVar.X0();
                break;
            default:
                bw3 bw3Var = mebVar.P1;
                if (mebVar.isShowing()) {
                    bw3Var.d.requestFocus();
                    ol.F3(bw3Var.d);
                    break;
                }
                break;
        }
    }
}
