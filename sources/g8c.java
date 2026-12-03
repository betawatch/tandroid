// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class g8c extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new g8c());
    }

    public static bec i(TL_wallet.walletTransaction wallettransaction, h8c h8cVar) {
        bec L = bec.L(g8c.class);
        f8c f8cVar = new f8c(wallettransaction);
        f8cVar.set(wallettransaction);
        f8cVar.id = wallettransaction.id;
        f8cVar.random_id = wallettransaction.random_id;
        f8cVar.gasless = wallettransaction.gasless;
        f8cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        f8cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        f8cVar.nft = wallettransaction.nft;
        L.H = f8cVar;
        L.I = h8cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : h8cVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof f8c ? ((f8c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof f8c ? ((f8c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((i8c) view).h((TL_wallet.walletTransaction) becVar.H, (h8c) becVar.I, z);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        Object obj = becVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = becVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new i8c(i, rtbVar, context);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        Object obj = becVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = becVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // aec
    public final boolean f() {
        return true;
    }
}
