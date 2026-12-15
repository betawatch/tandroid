// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;

    public /* synthetic */ b85(c cVar, qmc qmcVar) {
        this.a = (byte) 0;
        this.b = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                qmcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                qmcVar.a(null, "CANCELLED");
                break;
            case 2:
                qmcVar.a(null, "EMPTY");
                break;
            case 3:
                qmcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                qmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                qmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                bg4.b("StarsController.buy onCanceled");
                bm.f3(new b85(qmcVar, (byte) 3));
                break;
            case 7:
                qmcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                qmcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                qmcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                qmcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                qmcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ b85(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }
}
