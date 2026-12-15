// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smc b;

    public /* synthetic */ c85(c cVar, smc smcVar) {
        this.a = (byte) 0;
        this.b = smcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                smcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                smcVar.a(null, "CANCELLED");
                break;
            case 2:
                smcVar.a(null, "EMPTY");
                break;
            case 3:
                smcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                smcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                smcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                cg4.b("StarsController.buy onCanceled");
                bm.f3(new c85(smcVar, (byte) 3));
                break;
            case 7:
                smcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                smcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                smcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                smcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                smcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                smcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                smcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                smcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                smcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ c85(smc smcVar, byte b) {
        this.a = b;
        this.b = smcVar;
    }
}
