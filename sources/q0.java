// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q0 extends y3a {
    public final /* synthetic */ o3a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, kqb kqbVar, o3a[] o3aVarArr) {
        super(null, context, true, num, 15, kqbVar);
        this.g2 = s0Var;
        this.f2 = o3aVarArr;
    }

    @Override // y3a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || wza.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || ce7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // y3a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.c2 = l;
        s0Var.b1();
        s0Var.a1();
        o3a o3aVar = this.f2[0];
        if (o3aVar != null) {
            s0Var.d2 = null;
            o3aVar.dismiss();
        }
    }
}
