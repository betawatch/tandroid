// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a9f extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new a9f());
    }

    public static zef i(TL_wallet.walletTransaction wallettransaction, b9f b9fVar) {
        zef M = zef.M(a9f.class);
        z8f z8fVar = new z8f(wallettransaction);
        z8fVar.set(wallettransaction);
        z8fVar.id = wallettransaction.id;
        z8fVar.random_id = wallettransaction.random_id;
        z8fVar.gasless = wallettransaction.gasless;
        z8fVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        z8fVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        z8fVar.nft = wallettransaction.nft;
        M.H = z8fVar;
        M.I = b9fVar;
        hcd hcdVar = wallettransaction.peer;
        M.m = hcdVar == null ? null : b9fVar.a(hcdVar.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof z8f ? ((z8f) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof z8f ? ((z8f) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((c9f) view).h((TL_wallet.walletTransaction) zefVar.H, (b9f) zefVar.I, z);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        Object obj = zefVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zefVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new c9f(i, aveVar, context);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        Object obj = zefVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zefVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yef
    public final boolean f() {
        return true;
    }
}
