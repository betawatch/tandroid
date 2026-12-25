// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p0 extends xia {
    public final /* synthetic */ oia[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, z6c z6cVar, oia[] oiaVarArr) {
        super(null, context, true, num, 15, z6cVar);
        this.j2 = r0Var;
        this.i2 = oiaVarArr;
    }

    @Override // xia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || zfb.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || cq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        oia oiaVar = this.i2[0];
        if (oiaVar != null) {
            r0Var.c2 = null;
            oiaVar.dismiss();
        }
    }
}
