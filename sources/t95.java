// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ w7f d;
    public final /* synthetic */ rc5 e;

    public /* synthetic */ t95(c cVar, boolean[] zArr, w7f w7fVar, rc5 rc5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = w7fVar;
        this.e = rc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc5 rc5Var = this.e;
        final w7f w7fVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 != null) {
                        walletEngine2.previewTonConnect(rc5Var, new w7f() { // from class: y95
                            @Override // w7f
                            public final void a(Object obj, Object obj2) {
                                byte b3 = b2;
                                w7f w7fVar2 = w7fVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b3) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        w7fVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 != null) {
                        final byte b3 = 1;
                        walletEngine22.previewTonConnect(rc5Var, new w7f() { // from class: y95
                            @Override // w7f
                            public final void a(Object obj, Object obj2) {
                                byte b32 = b3;
                                w7f w7fVar2 = w7fVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b32) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            w7fVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        w7fVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
        }
    }
}
