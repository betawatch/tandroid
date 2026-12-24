// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ m85(c cVar, vpc vpcVar) {
        this.a = (byte) 0;
        this.b = vpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                vpcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                vpcVar.a(null, "CANCELLED");
                break;
            case 2:
                vpcVar.a(null, "EMPTY");
                break;
            case 3:
                vpcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                vpcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                vpcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                zf4.b("StarsController.buy onCanceled");
                bm.g3(new m85(vpcVar, (byte) 3));
                break;
            case 7:
                vpcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                vpcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                vpcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                vpcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                vpcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ m85(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }
}
