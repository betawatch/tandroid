// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q0 extends m9a {
    public final /* synthetic */ c9a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, iwb iwbVar, c9a[] c9aVarArr) {
        super(null, context, true, num, 15, iwbVar);
        this.g2 = s0Var;
        this.f2 = c9aVarArr;
    }

    @Override // m9a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || s5b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || xi7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        c9a c9aVar = this.f2[0];
        if (c9aVar != null) {
            s0Var.Z1 = null;
            c9aVar.dismiss();
        }
    }
}
