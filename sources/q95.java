// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;

    public /* synthetic */ q95(c cVar, w7f w7fVar) {
        this.a = (byte) 0;
        this.b = w7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                w7fVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                w7fVar.a(null, "CANCELLED");
                break;
            case 2:
                w7fVar.a(null, "EMPTY");
                break;
            case 3:
                w7fVar.a(Boolean.FALSE, null);
                break;
            case 4:
                w7fVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                w7fVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                tg4.b("StarsController.buy onCanceled");
                nm.h3(new q95(w7fVar, (byte) 3));
                break;
            case 7:
                w7fVar.a(null, Boolean.FALSE);
                break;
            case 8:
                w7fVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                w7fVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                w7fVar.a(null, "Transaction hash is required");
                break;
            case 13:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                w7fVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ q95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }
}
