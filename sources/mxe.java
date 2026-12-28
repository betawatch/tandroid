// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mxe extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new mxe());
    }

    public static d3f i(TL_wallet.walletTransaction wallettransaction, nxe nxeVar) {
        d3f M = d3f.M(mxe.class);
        lxe lxeVar = new lxe(wallettransaction);
        lxeVar.set(wallettransaction);
        lxeVar.id = wallettransaction.id;
        lxeVar.random_id = wallettransaction.random_id;
        lxeVar.gasless = wallettransaction.gasless;
        lxeVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        lxeVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        lxeVar.nft = wallettransaction.nft;
        M.H = lxeVar;
        M.I = nxeVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : nxeVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof lxe ? ((lxe) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof lxe ? ((lxe) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((oxe) view).h((TL_wallet.walletTransaction) d3fVar.H, (nxe) d3fVar.I, z);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        Object obj = d3fVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = d3fVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new oxe(i, wieVar, context);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        Object obj = d3fVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = d3fVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // c3f
    public final boolean f() {
        return true;
    }
}
