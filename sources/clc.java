// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class clc extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new clc());
    }

    public static zqc i(TL_wallet.walletTransaction wallettransaction, dlc dlcVar) {
        zqc M = zqc.M(clc.class);
        blc blcVar = new blc(wallettransaction);
        blcVar.set(wallettransaction);
        blcVar.id = wallettransaction.id;
        blcVar.random_id = wallettransaction.random_id;
        blcVar.gasless = wallettransaction.gasless;
        blcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        blcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        blcVar.nft = wallettransaction.nft;
        M.H = blcVar;
        M.I = dlcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : dlcVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof blc ? ((blc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof blc ? ((blc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.A0(wallettransaction, wallettransaction2) || c.A0(wallettransaction3, wallettransaction4);
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((elc) view).h((TL_wallet.walletTransaction) zqcVar.H, (dlc) zqcVar.I, z);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        Object obj = zqcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zqcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new elc(i, f6cVar, context);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        Object obj = zqcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zqcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yqc
    public final boolean f() {
        return true;
    }
}
