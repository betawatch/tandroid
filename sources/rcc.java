// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rcc extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new rcc());
    }

    public static iic i(TL_wallet.walletTransaction wallettransaction, scc sccVar) {
        iic M = iic.M(rcc.class);
        qcc qccVar = new qcc(wallettransaction);
        qccVar.set(wallettransaction);
        qccVar.id = wallettransaction.id;
        qccVar.random_id = wallettransaction.random_id;
        qccVar.gasless = wallettransaction.gasless;
        qccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        qccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        qccVar.nft = wallettransaction.nft;
        M.H = qccVar;
        M.I = sccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : sccVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof qcc ? ((qcc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof qcc ? ((qcc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.A0(wallettransaction, wallettransaction2) || c.A0(wallettransaction3, wallettransaction4);
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((tcc) view).h((TL_wallet.walletTransaction) iicVar.H, (scc) iicVar.I, z);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        Object obj = iicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = iicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new tcc(i, aybVar, context);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        Object obj = iicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = iicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // hic
    public final boolean f() {
        return true;
    }
}
