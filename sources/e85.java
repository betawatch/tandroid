// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmc b;

    public /* synthetic */ e85(c cVar, vmc vmcVar) {
        this.a = (byte) 0;
        this.b = vmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                vmcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                vmcVar.a(null, "CANCELLED");
                break;
            case 2:
                vmcVar.a(null, "EMPTY");
                break;
            case 3:
                vmcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                vmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                vmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                cg4.b("StarsController.buy onCanceled");
                bm.f3(new e85(vmcVar, (byte) 3));
                break;
            case 7:
                vmcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                vmcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                vmcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                vmcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                vmcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ e85(vmc vmcVar, byte b) {
        this.a = b;
        this.b = vmcVar;
    }
}
