// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p0 extends v9a {
    public final /* synthetic */ m9a[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, wie wieVar, m9a[] m9aVarArr) {
        super(null, context, true, num, 15, wieVar);
        this.j2 = r0Var;
        this.i2 = m9aVarArr;
    }

    @Override // v9a
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || o5b.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || gj7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        m9a m9aVar = this.i2[0];
        if (m9aVar != null) {
            r0Var.c2 = null;
            m9aVar.dismiss();
        }
    }
}
