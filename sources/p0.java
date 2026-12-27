// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p0 extends pja {
    public final /* synthetic */ gja[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, krd krdVar, gja[] gjaVarArr) {
        super(null, context, true, num, 15, krdVar);
        this.j2 = r0Var;
        this.i2 = gjaVarArr;
    }

    @Override // pja
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || sgb.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || kq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        gja gjaVar = this.i2[0];
        if (gjaVar != null) {
            r0Var.c2 = null;
            gjaVar.dismiss();
        }
    }
}
