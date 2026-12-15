// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ jmc d;
    public final /* synthetic */ bb5 e;

    public /* synthetic */ b85(c cVar, boolean[] zArr, jmc jmcVar, bb5 bb5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = jmcVar;
        this.e = bb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bb5 bb5Var = this.e;
        final jmc jmcVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 != null) {
                        walletEngine2.previewTonConnect(bb5Var, new jmc() { // from class: g85
                            @Override // jmc
                            public final void a(Object obj, Object obj2) {
                                byte b3 = b2;
                                jmc jmcVar2 = jmcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b3) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            jmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            jmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        jmcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 != null) {
                        final byte b3 = 1;
                        walletEngine22.previewTonConnect(bb5Var, new jmc() { // from class: g85
                            @Override // jmc
                            public final void a(Object obj, Object obj2) {
                                byte b32 = b3;
                                jmc jmcVar2 = jmcVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b32) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            jmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            jmcVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        jmcVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
        }
    }
}
