// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p0 extends pia {
    public final /* synthetic */ gia[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, bqd bqdVar, gia[] giaVarArr) {
        super(null, context, true, num, 15, bqdVar);
        this.j2 = r0Var;
        this.i2 = giaVarArr;
    }

    @Override // pia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || tfb.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || wp7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        gia giaVar = this.i2[0];
        if (giaVar != null) {
            r0Var.c2 = null;
            giaVar.dismiss();
        }
    }
}
