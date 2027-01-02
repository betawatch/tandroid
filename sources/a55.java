// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class a55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;

    public /* synthetic */ a55(c cVar, qjf qjfVar) {
        this.a = (byte) 0;
        this.b = qjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                qjfVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                int i = LocalTranslate.a;
                qjfVar.a(null, Float.valueOf(0.0f));
                break;
            case 2:
                qjfVar.a(null, "CANCELLED");
                break;
            case 3:
                qjfVar.a(null, "EMPTY");
                break;
            case 4:
                qjfVar.a(Boolean.FALSE, null);
                break;
            case 5:
                qjfVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 6:
                qjfVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 7:
                xc4.b("StarsController.buy onCanceled");
                pm.h3(new a55(qjfVar, (byte) 4));
                break;
            case 8:
                qjfVar.a(null, Boolean.FALSE);
                break;
            case 9:
                qjfVar.a(null, "Wallet engine is closed");
                break;
            case 10:
                qjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                qjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 12:
                qjfVar.a(null, "Recovery phrase is required");
                break;
            case 13:
                qjfVar.a(null, "Transaction hash is required");
                break;
            case 14:
                qjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 15:
                qjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                qjfVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ a55(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }
}
