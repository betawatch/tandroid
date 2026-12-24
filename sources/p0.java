// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p0 extends xja {
    public final /* synthetic */ oja[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, h8c h8cVar, oja[] ojaVarArr) {
        super(null, context, true, num, 15, h8cVar);
        this.j2 = r0Var;
        this.i2 = ojaVarArr;
    }

    @Override // xja
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || ygb.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || pq7.f1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        oja ojaVar = this.i2[0];
        if (ojaVar != null) {
            r0Var.c2 = null;
            ojaVar.dismiss();
        }
    }
}
