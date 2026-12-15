// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q0 extends naa {
    public final /* synthetic */ caa[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, ayb aybVar, caa[] caaVarArr) {
        super(null, context, true, num, 15, aybVar);
        this.g2 = s0Var;
        this.f2 = caaVarArr;
    }

    @Override // naa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || e7b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || mj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        caa caaVar = this.f2[0];
        if (caaVar != null) {
            s0Var.Z1 = null;
            caaVar.dismiss();
        }
    }
}
