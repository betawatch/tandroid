// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q0 extends jaa {
    public final /* synthetic */ y9a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, rxb rxbVar, y9a[] y9aVarArr) {
        super(null, context, true, num, 15, rxbVar);
        this.g2 = s0Var;
        this.f2 = y9aVarArr;
    }

    @Override // jaa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || a7b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || ij7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        y9a y9aVar = this.f2[0];
        if (y9aVar != null) {
            s0Var.Z1 = null;
            y9aVar.dismiss();
        }
    }
}
