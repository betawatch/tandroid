// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class u95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ nbf d;
    public final /* synthetic */ tc5 e;

    public /* synthetic */ u95(c cVar, boolean[] zArr, nbf nbfVar, tc5 tc5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = nbfVar;
        this.e = tc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc5 tc5Var = this.e;
        final nbf nbfVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 != null) {
                        walletEngine2.previewTonConnect(tc5Var, new nbf() { // from class: z95
                            @Override // nbf
                            public final void a(Object obj, Object obj2) {
                                byte b3 = b2;
                                nbf nbfVar2 = nbfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b3) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        nbfVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 != null) {
                        final byte b3 = 1;
                        walletEngine22.previewTonConnect(tc5Var, new nbf() { // from class: z95
                            @Override // nbf
                            public final void a(Object obj, Object obj2) {
                                byte b32 = b3;
                                nbf nbfVar2 = nbfVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b32) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!zArr2[0]) {
                                            nbfVar2.a(wallettransaction, str);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        nbfVar.a(null, "NULL_ENGINE");
                        break;
                    }
                }
                break;
        }
    }
}
