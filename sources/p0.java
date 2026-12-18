// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p0 extends iia {
    public final /* synthetic */ zha[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, f6c f6cVar, zha[] zhaVarArr) {
        super(null, context, true, num, 15, f6cVar);
        this.j2 = r0Var;
        this.i2 = zhaVarArr;
    }

    @Override // iia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || afb.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || ep7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.V0();
        r0Var.U0();
        zha zhaVar = this.i2[0];
        if (zhaVar != null) {
            r0Var.c2 = null;
            zhaVar.dismiss();
        }
    }
}
