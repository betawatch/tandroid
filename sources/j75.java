// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkc b;

    public /* synthetic */ j75(c cVar, zkc zkcVar) {
        this.a = (byte) 0;
        this.b = zkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                zkcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                zkcVar.a(null, "CANCELLED");
                break;
            case 2:
                zkcVar.a(null, "EMPTY");
                break;
            case 3:
                zkcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                zkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                zkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                mf4.b("StarsController.buy onCanceled");
                bm.f3(new j75(zkcVar, (byte) 3));
                break;
            case 7:
                zkcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                zkcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                zkcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                zkcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                zkcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ j75(zkc zkcVar, byte b) {
        this.a = b;
        this.b = zkcVar;
    }
}
