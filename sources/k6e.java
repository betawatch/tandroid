// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class k6e extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new k6e());
    }

    public static lce i(TL_wallet.walletTransaction wallettransaction, l6e l6eVar) {
        lce M = lce.M(k6e.class);
        j6e j6eVar = new j6e(wallettransaction);
        j6eVar.set(wallettransaction);
        j6eVar.id = wallettransaction.id;
        j6eVar.random_id = wallettransaction.random_id;
        j6eVar.gasless = wallettransaction.gasless;
        j6eVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        j6eVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        j6eVar.nft = wallettransaction.nft;
        M.H = j6eVar;
        M.I = l6eVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : l6eVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof j6e ? ((j6e) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof j6e ? ((j6e) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((m6e) view).h((TL_wallet.walletTransaction) lceVar.H, (l6e) lceVar.I, z);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        Object obj = lceVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = lceVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new m6e(i, krdVar, context);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        Object obj = lceVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = lceVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // kce
    public final boolean f() {
        return true;
    }
}
