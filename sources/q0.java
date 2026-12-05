// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q0 extends g8a {
    public final /* synthetic */ w7a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, hvb hvbVar, w7a[] w7aVarArr) {
        super(null, context, true, num, 15, hvbVar);
        this.g2 = s0Var;
        this.f2 = w7aVarArr;
    }

    @Override // g8a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || o4b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || kh7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        w7a w7aVar = this.f2[0];
        if (w7aVar != null) {
            s0Var.Z1 = null;
            w7aVar.dismiss();
        }
    }
}
