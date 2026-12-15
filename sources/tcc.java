// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class tcc extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new tcc());
    }

    public static kic i(TL_wallet.walletTransaction wallettransaction, ucc uccVar) {
        kic M = kic.M(tcc.class);
        scc sccVar = new scc(wallettransaction);
        sccVar.set(wallettransaction);
        sccVar.id = wallettransaction.id;
        sccVar.random_id = wallettransaction.random_id;
        sccVar.gasless = wallettransaction.gasless;
        sccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        sccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        sccVar.nft = wallettransaction.nft;
        M.H = sccVar;
        M.I = uccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : uccVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof scc ? ((scc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof scc ? ((scc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.A0(wallettransaction, wallettransaction2) || c.A0(wallettransaction3, wallettransaction4);
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((vcc) view).h((TL_wallet.walletTransaction) kicVar.H, (ucc) kicVar.I, z);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        Object obj = kicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = kicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vcc(i, cybVar, context);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        Object obj = kicVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = kicVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // jic
    public final boolean f() {
        return true;
    }
}
