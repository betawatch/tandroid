// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class q55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;

    public /* synthetic */ q55(c cVar, jic jicVar) {
        this.a = (byte) 0;
        this.b = jicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                jicVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                jicVar.a(null, "CANCELLED");
                break;
            case 2:
                jicVar.a(null, "EMPTY");
                break;
            case 3:
                jicVar.a(Boolean.FALSE, null);
                break;
            case 4:
                jicVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                jicVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                ve4.b("StarsController.buy onCanceled");
                ol.d3(new q55(jicVar, (byte) 3));
                break;
            case 7:
                jicVar.a(null, Boolean.FALSE);
                break;
            case 8:
                jicVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                jicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                jicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                jicVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                jicVar.a(null, "Transaction hash is required");
                break;
            case 13:
                jicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                jicVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                jicVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ q55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }
}
