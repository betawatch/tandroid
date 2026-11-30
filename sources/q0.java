// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q0 extends f5a {
    public final /* synthetic */ v4a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, trb trbVar, v4a[] v4aVarArr) {
        super(null, context, true, num, 15, trbVar);
        this.g2 = s0Var;
        this.f2 = v4aVarArr;
    }

    @Override // f5a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || e1b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || ef7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.c2 = l;
        s0Var.b1();
        s0Var.a1();
        v4a v4aVar = this.f2[0];
        if (v4aVar != null) {
            s0Var.d2 = null;
            v4aVar.dismiss();
        }
    }
}
