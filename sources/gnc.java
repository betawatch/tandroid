// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gnc extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new gnc());
    }

    public static htc i(TL_wallet.walletTransaction wallettransaction, hnc hncVar) {
        htc M = htc.M(gnc.class);
        fnc fncVar = new fnc(wallettransaction);
        fncVar.set(wallettransaction);
        fncVar.id = wallettransaction.id;
        fncVar.random_id = wallettransaction.random_id;
        fncVar.gasless = wallettransaction.gasless;
        fncVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        fncVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        fncVar.nft = wallettransaction.nft;
        M.H = fncVar;
        M.I = hncVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : hncVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof fnc ? ((fnc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof fnc ? ((fnc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((inc) view).h((TL_wallet.walletTransaction) htcVar.H, (hnc) htcVar.I, z);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        Object obj = htcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = htcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new inc(i, h8cVar, context);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        Object obj = htcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = htcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // gtc
    public final boolean f() {
        return true;
    }
}
