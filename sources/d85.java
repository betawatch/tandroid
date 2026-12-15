// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ qmc d;
    public final /* synthetic */ db5 e;

    public /* synthetic */ d85(c cVar, boolean[] zArr, qmc qmcVar, db5 db5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = qmcVar;
        this.e = db5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db5 db5Var = this.e;
        final qmc qmcVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 != null) {
                        walletEngine2.previewTonConnect(db5Var, new qmc() { // from class: i85
                            @Override // qmc
                            public final void a(Object obj, Object obj2) {
                                byte b3 = b2;
                                qmc qmcVar2 = qmcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b3) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            qmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            qmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        qmcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 != null) {
                        final byte b3 = 1;
                        walletEngine22.previewTonConnect(db5Var, new qmc() { // from class: i85
                            @Override // qmc
                            public final void a(Object obj, Object obj2) {
                                byte b32 = b3;
                                qmc qmcVar2 = qmcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b32) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            qmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            qmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        qmcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
        }
    }
}
