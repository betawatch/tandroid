// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;

    public /* synthetic */ sc5(c cVar, rvc rvcVar) {
        this.a = (byte) 0;
        this.b = rvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                rvcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                rvcVar.a(null, "CANCELLED");
                break;
            case 2:
                rvcVar.a(null, "EMPTY");
                break;
            case 3:
                rvcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                rvcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                rvcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                pj4.b("StarsController.buy onCanceled");
                cm.f3(new sc5(rvcVar, (byte) 3));
                break;
            case 7:
                rvcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                rvcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                rvcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                rvcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                rvcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ sc5(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }
}
