// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ud5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;

    public /* synthetic */ ud5(c cVar, jhe jheVar) {
        this.a = (byte) 0;
        this.b = jheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                jheVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                jheVar.a(null, "CANCELLED");
                break;
            case 2:
                jheVar.a(null, "EMPTY");
                break;
            case 3:
                jheVar.a(Boolean.FALSE, null);
                break;
            case 4:
                jheVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                jheVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                mk4.b("StarsController.buy onCanceled");
                an.h3(new ud5(jheVar, (byte) 3));
                break;
            case 7:
                jheVar.a(null, Boolean.FALSE);
                break;
            case 8:
                jheVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                jheVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                jheVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                jheVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                jheVar.a(null, "Transaction hash is required");
                break;
            case 13:
                jheVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                jheVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                jheVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ ud5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }
}
