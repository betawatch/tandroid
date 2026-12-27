// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class td5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;

    public /* synthetic */ td5(c cVar, xfe xfeVar) {
        this.a = (byte) 0;
        this.b = xfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                xfeVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                xfeVar.a(null, "CANCELLED");
                break;
            case 2:
                xfeVar.a(null, "EMPTY");
                break;
            case 3:
                xfeVar.a(Boolean.FALSE, null);
                break;
            case 4:
                xfeVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                xfeVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                lk4.b("StarsController.buy onCanceled");
                an.h3(new td5(xfeVar, (byte) 3));
                break;
            case 7:
                xfeVar.a(null, Boolean.FALSE);
                break;
            case 8:
                xfeVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                xfeVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                xfeVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                xfeVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                xfeVar.a(null, "Transaction hash is required");
                break;
            case 13:
                xfeVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                xfeVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                xfeVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ td5(xfe xfeVar, byte b) {
        this.a = b;
        this.b = xfeVar;
    }
}
