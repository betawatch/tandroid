// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class h8c extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new h8c());
    }

    public static cec i(TL_wallet.walletTransaction wallettransaction, i8c i8cVar) {
        cec L = cec.L(h8c.class);
        g8c g8cVar = new g8c(wallettransaction);
        g8cVar.set(wallettransaction);
        g8cVar.id = wallettransaction.id;
        g8cVar.random_id = wallettransaction.random_id;
        g8cVar.gasless = wallettransaction.gasless;
        g8cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        g8cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        g8cVar.nft = wallettransaction.nft;
        L.H = g8cVar;
        L.I = i8cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : i8cVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof g8c ? ((g8c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof g8c ? ((g8c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((j8c) view).h((TL_wallet.walletTransaction) cecVar.H, (i8c) cecVar.I, z);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = cecVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new j8c(i, stbVar, context);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = cecVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // bec
    public final boolean f() {
        return true;
    }
}
