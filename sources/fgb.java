// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class fgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;

    public /* synthetic */ fgb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = jgbVar.P1.d.getText().toString();
                jgbVar.Z1 = ConnectionsManager.getInstance(jgbVar.a).sendRequest(getwebpagepreview, new yt9(jgbVar, (byte) 14));
                break;
            case 1:
                jgbVar.X0();
                break;
            default:
                hw3 hw3Var = jgbVar.P1;
                if (jgbVar.isShowing()) {
                    hw3Var.d.requestFocus();
                    ul.G3(hw3Var.d);
                    break;
                }
                break;
        }
    }
}
