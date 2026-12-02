// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q0 extends i6a {
    public final /* synthetic */ y5a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, atb atbVar, y5a[] y5aVarArr) {
        super(null, context, true, num, 15, atbVar);
        this.g2 = s0Var;
        this.f2 = y5aVarArr;
    }

    @Override // i6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || j2b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || fg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        y5a y5aVar = this.f2[0];
        if (y5aVar != null) {
            s0Var.Z1 = null;
            y5aVar.dismiss();
        }
    }
}
