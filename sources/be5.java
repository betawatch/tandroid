// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class be5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;

    public /* synthetic */ be5(c cVar, dyc dycVar) {
        this.a = (byte) 0;
        this.b = dycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                dycVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                dycVar.a(null, "CANCELLED");
                break;
            case 2:
                dycVar.a(null, "EMPTY");
                break;
            case 3:
                dycVar.a(Boolean.FALSE, null);
                break;
            case 4:
                dycVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                dycVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                tk4.b("StarsController.buy onCanceled");
                cn.g3(new be5(dycVar, (byte) 3));
                break;
            case 7:
                dycVar.a(null, Boolean.FALSE);
                break;
            case 8:
                dycVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                dycVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                dycVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                dycVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                dycVar.a(null, "Transaction hash is required");
                break;
            case 13:
                dycVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                dycVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                dycVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ be5(dyc dycVar, byte b) {
        this.a = b;
        this.b = dycVar;
    }
}
