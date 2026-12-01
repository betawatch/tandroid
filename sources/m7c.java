// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class m7c extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new m7c());
    }

    public static fdc i(TL_wallet.walletTransaction wallettransaction, n7c n7cVar) {
        fdc L = fdc.L(m7c.class);
        l7c l7cVar = new l7c(wallettransaction);
        l7cVar.set(wallettransaction);
        l7cVar.id = wallettransaction.id;
        l7cVar.random_id = wallettransaction.random_id;
        l7cVar.gasless = wallettransaction.gasless;
        l7cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        l7cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        l7cVar.nft = wallettransaction.nft;
        L.H = l7cVar;
        L.I = n7cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : n7cVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof l7c ? ((l7c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof l7c ? ((l7c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((o7c) view).h((TL_wallet.walletTransaction) fdcVar.H, (n7c) fdcVar.I, z);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        Object obj = fdcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = fdcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new o7c(i, ysbVar, context);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        Object obj = fdcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = fdcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // edc
    public final boolean f() {
        return true;
    }
}
