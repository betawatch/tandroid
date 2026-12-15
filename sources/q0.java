// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q0 extends paa {
    public final /* synthetic */ eaa[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, cyb cybVar, eaa[] eaaVarArr) {
        super(null, context, true, num, 15, cybVar);
        this.g2 = s0Var;
        this.f2 = eaaVarArr;
    }

    @Override // paa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || g7b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || oj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        eaa eaaVar = this.f2[0];
        if (eaaVar != null) {
            s0Var.Z1 = null;
            eaaVar.dismiss();
        }
    }
}
