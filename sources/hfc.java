// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class hfc extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new hfc());
    }

    public static ykc i(TL_wallet.walletTransaction wallettransaction, ifc ifcVar) {
        ykc M = ykc.M(hfc.class);
        gfc gfcVar = new gfc(wallettransaction);
        gfcVar.set(wallettransaction);
        gfcVar.id = wallettransaction.id;
        gfcVar.random_id = wallettransaction.random_id;
        gfcVar.gasless = wallettransaction.gasless;
        gfcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        gfcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        gfcVar.nft = wallettransaction.nft;
        M.H = gfcVar;
        M.I = ifcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : ifcVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof gfc ? ((gfc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof gfc ? ((gfc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((jfc) view).h((TL_wallet.walletTransaction) ykcVar.H, (ifc) ykcVar.I, z);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        Object obj = ykcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ykcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jfc(i, k0cVar, context);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        Object obj = ykcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ykcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xkc
    public final boolean f() {
        return true;
    }
}
