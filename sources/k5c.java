// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class k5c extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new k5c());
    }

    public static ebc i(TL_wallet.walletTransaction wallettransaction, l5c l5cVar) {
        ebc K = ebc.K(k5c.class);
        j5c j5cVar = new j5c(wallettransaction);
        j5cVar.set(wallettransaction);
        j5cVar.id = wallettransaction.id;
        j5cVar.random_id = wallettransaction.random_id;
        j5cVar.gasless = wallettransaction.gasless;
        j5cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        j5cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        j5cVar.nft = wallettransaction.nft;
        K.H = j5cVar;
        K.I = l5cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        K.m = walletTransactionPeer == null ? null : l5cVar.a(walletTransactionPeer.address);
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof j5c ? ((j5c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof j5c ? ((j5c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.w0(wallettransaction, wallettransaction2) || c.w0(wallettransaction3, wallettransaction4);
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((m5c) view).h((TL_wallet.walletTransaction) ebcVar.H, (l5c) ebcVar.I, z);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        Object obj = ebcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ebcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new m5c(i, wqbVar, context);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        Object obj = ebcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ebcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // dbc
    public final boolean f() {
        return true;
    }
}
