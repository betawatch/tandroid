// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iic b;

    public /* synthetic */ p55(c cVar, iic iicVar) {
        this.a = (byte) 0;
        this.b = iicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                iicVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                iicVar.a(null, "CANCELLED");
                break;
            case 2:
                iicVar.a(null, "EMPTY");
                break;
            case 3:
                iicVar.a(Boolean.FALSE, null);
                break;
            case 4:
                iicVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                iicVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                ue4.b("StarsController.buy onCanceled");
                ol.d3(new p55(iicVar, (byte) 3));
                break;
            case 7:
                iicVar.a(null, Boolean.FALSE);
                break;
            case 8:
                iicVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                iicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                iicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                iicVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                iicVar.a(null, "Transaction hash is required");
                break;
            case 13:
                iicVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                iicVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                iicVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ p55(iic iicVar, byte b) {
        this.a = b;
        this.b = iicVar;
    }
}
