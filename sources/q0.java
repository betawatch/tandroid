// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q0 extends g4a {
    public final /* synthetic */ w3a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, wqb wqbVar, w3a[] w3aVarArr) {
        super(null, context, true, num, 15, wqbVar);
        this.g2 = s0Var;
        this.f2 = w3aVarArr;
    }

    @Override // g4a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || e0b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || ye7.f1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.c2 = l;
        s0Var.b1();
        s0Var.a1();
        w3a w3aVar = this.f2[0];
        if (w3aVar != null) {
            s0Var.d2 = null;
            w3aVar.dismiss();
        }
    }
}
