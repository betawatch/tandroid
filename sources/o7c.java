// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class o7c extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new o7c());
    }

    public static hdc i(TL_wallet.walletTransaction wallettransaction, p7c p7cVar) {
        hdc L = hdc.L(o7c.class);
        n7c n7cVar = new n7c(wallettransaction);
        n7cVar.set(wallettransaction);
        n7cVar.id = wallettransaction.id;
        n7cVar.random_id = wallettransaction.random_id;
        n7cVar.gasless = wallettransaction.gasless;
        n7cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        n7cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        n7cVar.nft = wallettransaction.nft;
        L.H = n7cVar;
        L.I = p7cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : p7cVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof n7c ? ((n7c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof n7c ? ((n7c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((q7c) view).h((TL_wallet.walletTransaction) hdcVar.H, (p7c) hdcVar.I, z);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        Object obj = hdcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = hdcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new q7c(i, atbVar, context);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        Object obj = hdcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = hdcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // gdc
    public final boolean f() {
        return true;
    }
}
