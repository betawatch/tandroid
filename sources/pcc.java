// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pcc extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new pcc());
    }

    public static gic i(TL_wallet.walletTransaction wallettransaction, qcc qccVar) {
        gic M = gic.M(pcc.class);
        occ occVar = new occ(wallettransaction);
        occVar.set(wallettransaction);
        occVar.id = wallettransaction.id;
        occVar.random_id = wallettransaction.random_id;
        occVar.gasless = wallettransaction.gasless;
        occVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        occVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        occVar.nft = wallettransaction.nft;
        M.H = occVar;
        M.I = qccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : qccVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof occ ? ((occ) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof occ ? ((occ) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.A0(wallettransaction, wallettransaction2) || c.A0(wallettransaction3, wallettransaction4);
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((rcc) view).h((TL_wallet.walletTransaction) gicVar.H, (qcc) gicVar.I, z);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        Object obj = gicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = gicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new rcc(i, yxbVar, context);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        Object obj = gicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = gicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // fic
    public final boolean f() {
        return true;
    }
}
