// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class icc extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new icc());
    }

    public static zhc i(TL_wallet.walletTransaction wallettransaction, jcc jccVar) {
        zhc M = zhc.M(icc.class);
        hcc hccVar = new hcc(wallettransaction);
        hccVar.set(wallettransaction);
        hccVar.id = wallettransaction.id;
        hccVar.random_id = wallettransaction.random_id;
        hccVar.gasless = wallettransaction.gasless;
        hccVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        hccVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        hccVar.nft = wallettransaction.nft;
        M.H = hccVar;
        M.I = jccVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : jccVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof hcc ? ((hcc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof hcc ? ((hcc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.A0(wallettransaction, wallettransaction2) || c.A0(wallettransaction3, wallettransaction4);
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((kcc) view).h((TL_wallet.walletTransaction) zhcVar.H, (jcc) zhcVar.I, z);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        Object obj = zhcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zhcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new kcc(i, rxbVar, context);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        Object obj = zhcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zhcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yhc
    public final boolean f() {
        return true;
    }
}
