// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class h6c extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new h6c());
    }

    public static acc i(TL_wallet.walletTransaction wallettransaction, i6c i6cVar) {
        acc K = acc.K(h6c.class);
        g6c g6cVar = new g6c(wallettransaction);
        g6cVar.set(wallettransaction);
        g6cVar.id = wallettransaction.id;
        g6cVar.random_id = wallettransaction.random_id;
        g6cVar.gasless = wallettransaction.gasless;
        g6cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        g6cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        g6cVar.nft = wallettransaction.nft;
        K.H = g6cVar;
        K.I = i6cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        K.m = walletTransactionPeer == null ? null : i6cVar.a(walletTransactionPeer.address);
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof g6c ? ((g6c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof g6c ? ((g6c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((j6c) view).h((TL_wallet.walletTransaction) accVar.H, (i6c) accVar.I, z);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        Object obj = accVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = accVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new j6c(i, trbVar, context);
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        Object obj = accVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = accVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // zbc
    public final boolean f() {
        return true;
    }
}
