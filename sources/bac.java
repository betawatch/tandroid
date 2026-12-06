// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class bac extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new bac());
    }

    public static yfc i(TL_wallet.walletTransaction wallettransaction, cac cacVar) {
        yfc L = yfc.L(bac.class);
        aac aacVar = new aac(wallettransaction);
        aacVar.set(wallettransaction);
        aacVar.id = wallettransaction.id;
        aacVar.random_id = wallettransaction.random_id;
        aacVar.gasless = wallettransaction.gasless;
        aacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        aacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        aacVar.nft = wallettransaction.nft;
        L.H = aacVar;
        L.I = cacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : cacVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof aac ? ((aac) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof aac ? ((aac) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((dac) view).h((TL_wallet.walletTransaction) yfcVar.H, (cac) yfcVar.I, z);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        Object obj = yfcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = yfcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new dac(i, nvbVar, context);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        Object obj = yfcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = yfcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xfc
    public final boolean f() {
        return true;
    }
}
