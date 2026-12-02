// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;

    public /* synthetic */ v45(c cVar, ohc ohcVar) {
        this.a = (byte) 0;
        this.b = ohcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                ohcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                ohcVar.a(null, "CANCELLED");
                break;
            case 2:
                ohcVar.a(null, "EMPTY");
                break;
            case 3:
                ohcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                ohcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                ohcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                zd4.b("StarsController.buy onCanceled");
                gl.d3(new v45(ohcVar, (byte) 3));
                break;
            case 7:
                ohcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                ohcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                ohcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                ohcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                ohcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ v45(ohc ohcVar, byte b) {
        this.a = b;
        this.b = ohcVar;
    }
}
