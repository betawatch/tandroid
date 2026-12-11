// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class pac extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new pac());
    }

    public static ggc i(TL_wallet.walletTransaction wallettransaction, qac qacVar) {
        ggc L = ggc.L(pac.class);
        oac oacVar = new oac(wallettransaction);
        oacVar.set(wallettransaction);
        oacVar.id = wallettransaction.id;
        oacVar.random_id = wallettransaction.random_id;
        oacVar.gasless = wallettransaction.gasless;
        oacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        oacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        oacVar.nft = wallettransaction.nft;
        L.H = oacVar;
        L.I = qacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : qacVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof oac ? ((oac) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof oac ? ((oac) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((rac) view).h((TL_wallet.walletTransaction) ggcVar.H, (qac) ggcVar.I, z);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        Object obj = ggcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ggcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new rac(i, ewbVar, context);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        Object obj = ggcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = ggcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // fgc
    public final boolean f() {
        return true;
    }
}
