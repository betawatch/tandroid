// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q0 extends x6a {
    public final /* synthetic */ n6a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, rtb rtbVar, n6a[] n6aVarArr) {
        super(null, context, true, num, 15, rtbVar);
        this.g2 = s0Var;
        this.f2 = n6aVarArr;
    }

    @Override // x6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || b3b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || yg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        n6a n6aVar = this.f2[0];
        if (n6aVar != null) {
            s0Var.Z1 = null;
            n6aVar.dismiss();
        }
    }
}
