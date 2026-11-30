// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zec b;

    public /* synthetic */ d35(c cVar, zec zecVar) {
        this.a = (byte) 0;
        this.b = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                zecVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                zecVar.a(null, "CANCELLED");
                break;
            case 2:
                zecVar.a(null, "EMPTY");
                break;
            case 3:
                zecVar.a(Boolean.FALSE, null);
                break;
            case 4:
                zecVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                zecVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                yc4.b("StarsController.buy onCanceled");
                gl.d3(new d35(zecVar, (byte) 3));
                break;
            case 7:
                zecVar.a(null, Boolean.FALSE);
                break;
            case 8:
                zecVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                zecVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                zecVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                zecVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                zecVar.a(null, "Transaction hash is required");
                break;
            case 13:
                zecVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                zecVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                zecVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ d35(zec zecVar, byte b) {
        this.a = b;
        this.b = zecVar;
    }
}
