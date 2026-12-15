// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q0 extends maa {
    public final /* synthetic */ baa[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, yxb yxbVar, baa[] baaVarArr) {
        super(null, context, true, num, 15, yxbVar);
        this.g2 = s0Var;
        this.f2 = baaVarArr;
    }

    @Override // maa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || d7b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || lj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        baa baaVar = this.f2[0];
        if (baaVar != null) {
            s0Var.Z1 = null;
            baaVar.dismiss();
        }
    }
}
