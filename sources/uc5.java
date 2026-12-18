// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ rvc d;
    public final /* synthetic */ vf5 e;

    public /* synthetic */ uc5(c cVar, boolean[] zArr, rvc rvcVar, vf5 vf5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = rvcVar;
        this.e = vf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf5 vf5Var = this.e;
        final rvc rvcVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 != null) {
                        walletEngine2.previewTonConnect(vf5Var, new rvc() { // from class: zc5
                            @Override // rvc
                            public final void a(Object obj, Object obj2) {
                                byte b3 = b2;
                                rvc rvcVar2 = rvcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b3) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            rvcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            rvcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        rvcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 != null) {
                        final byte b3 = 1;
                        walletEngine22.previewTonConnect(vf5Var, new rvc() { // from class: zc5
                            @Override // rvc
                            public final void a(Object obj, Object obj2) {
                                byte b32 = b3;
                                rvc rvcVar2 = rvcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b32) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            rvcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            rvcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        rvcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
        }
    }
}
