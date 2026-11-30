// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a5c extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new a5c());
    }

    public static tac i(TL_wallet.walletTransaction wallettransaction, b5c b5cVar) {
        tac K = tac.K(a5c.class);
        z4c z4cVar = new z4c(wallettransaction);
        z4cVar.set(wallettransaction);
        z4cVar.id = wallettransaction.id;
        z4cVar.random_id = wallettransaction.random_id;
        z4cVar.gasless = wallettransaction.gasless;
        z4cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        z4cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        z4cVar.nft = wallettransaction.nft;
        K.H = z4cVar;
        K.I = b5cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        K.m = walletTransactionPeer == null ? null : b5cVar.a(walletTransactionPeer.address);
        return K;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof z4c ? ((z4c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof z4c ? ((z4c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.w0(wallettransaction, wallettransaction2) || c.w0(wallettransaction3, wallettransaction4);
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((c5c) view).h((TL_wallet.walletTransaction) tacVar.H, (b5c) tacVar.I, z);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = tacVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new c5c(i, kqbVar, context);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = tacVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // sac
    public final boolean f() {
        return true;
    }
}
