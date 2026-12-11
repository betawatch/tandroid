// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;

    public /* synthetic */ j75(c cVar, qkc qkcVar) {
        this.a = (byte) 0;
        this.b = qkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                qkcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                qkcVar.a(null, "CANCELLED");
                break;
            case 2:
                qkcVar.a(null, "EMPTY");
                break;
            case 3:
                qkcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                qkcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                qkcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                lf4.b("StarsController.buy onCanceled");
                am.f3(new j75(qkcVar, (byte) 3));
                break;
            case 7:
                qkcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                qkcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                qkcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                qkcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                qkcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ j75(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }
}
