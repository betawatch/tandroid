// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class f65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ f65(c cVar, fkc fkcVar) {
        this.a = (byte) 0;
        this.b = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                fkcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                fkcVar.a(null, "CANCELLED");
                break;
            case 2:
                fkcVar.a(null, "EMPTY");
                break;
            case 3:
                fkcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                fkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                fkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                if4.b("StarsController.buy onCanceled");
                ul.e3(new f65(fkcVar, (byte) 3));
                break;
            case 7:
                fkcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                fkcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                fkcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                fkcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                fkcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ f65(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }
}
